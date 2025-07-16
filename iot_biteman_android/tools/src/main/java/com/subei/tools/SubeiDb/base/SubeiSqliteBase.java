package com.subei.tools.SubeiDb.base;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.subei.subei_tools.common.SubeiCommonJson;
import com.subei.subei_tools.commonLog.SubeiLogs;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;


public class SubeiSqliteBase<T> {

    protected Context mContext;
    protected SubeiSqlite helper;
    protected SQLiteDatabase db;

    protected String tag = "数据库操作";
    protected String tableName = ""; // 表名

    public <T> SubeiSqliteBase(Context context, String mTableName, Class<T> clazz) {

        tag = mTableName;
        tableName = mTableName;

        mContext = context;
        helper = SubeiSqlite.getInstance(context);
        db = helper.getWritableDatabase();

        if (!tableName.equals("")) {
            //创建表
            if (!SubeiSqlite.IsExistTable(db, tableName)) {
                execSql(SubeiSqlite.createTable(clazz, tableName));
            }
            //修改表
            else {
                List<String> tableColumns = SubeiSqlite.GetTableField(db, tableName);
                execSql(SubeiSqlite.updateTable(clazz, tableName, tableColumns));
            }
        }
    }

    ////////////////////////////////////

    //执行 sql
    public void execSql(String sql) {
        SubeiSqlite.execSql(db, sql);
    }

    //执行 sql
    public void execSql(List<String> sqls) {
        for (String sql : sqls) {
            SubeiSqlite.execSql(db, sql);
        }
    }

    //查询 sql
    public boolean search(String sql, String[] param, Callback callback) {
        return SubeiSqlite.search(db, sql, param, callback);
    }

    ///////////////////////////////////////

    //获得字段数据
    protected int GetCursorInt(Cursor cursor, String fieldName) {
        try {
            return cursor.getInt(cursor.getColumnIndex(fieldName));
        } catch (Exception ex) {
            SubeiLogs.e(tag, "字段查询失败---【" + fieldName + "】---" + ex.getMessage());
            return 0;
        }
    }

    //获得字段数据
    protected String GetCursorString(Cursor cursor, String fieldName) {
        try {
            return cursor.getString(cursor.getColumnIndex(fieldName));
        } catch (Exception ex) {
            SubeiLogs.e(tag, "字段查询失败---【" + fieldName + "】---" + ex.getMessage());
            return "";
        }
    }

    //获得字段数据
    protected double GetCursorDouble(Cursor cursor, String fieldName) {
        try {
            return cursor.getDouble(cursor.getColumnIndex(fieldName));
        } catch (Exception ex) {
            SubeiLogs.e(tag, "字段查询失败---【" + fieldName + "】---" + ex.getMessage());
            return 0;
        }
    }

    ////////////////////////////////////

    //新增
    protected void insertValues(ContentValues cValue) {
        try {
            db.insert(tableName, null, cValue);
            SubeiLogs.e(tag, "新增成功---" + tableName + "---" + SubeiCommonJson.getJson(cValue));
        } catch (Exception ex) {
            SubeiLogs.e(tag, "新增失败---" + ex.getMessage());
        }
    }

    //修改
    protected void updateValues(int id, ContentValues cValue) {
        try {
            if (id > 0) {
                String whereClause = "id=?";
                String[] whereArgs = {String.valueOf(id)};
                db.update(tableName, cValue, whereClause, whereArgs);
            } else {
                db.update(tableName, cValue, "", null);
            }
        } catch (Exception ex) {
            SubeiLogs.e(tag, "修改失败---" + ex.getMessage());
        }
    }

    //修改
    protected void updateValues(ContentValues cValue, String whereClause, String[] whereArgs) {
        try {
            db.update(tableName, cValue, whereClause, whereArgs);
        } catch (Exception ex) {
            SubeiLogs.e(tag, "修改失败---" + ex.getMessage());
        }
    }

    //获得取大ID
    public int getIdMax() {

        final int[] id = {0};

        final String[] sql = {"select max(id) as id from " + tableName};
        search(sql[0], null, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                id[0] = GetCursorInt(cursor, "id");
            }
        });

        return id[0];
    }

    //获得表的行数
    public int getRowCount() {

        final int[] rowcount = {0};
        if (tableName.equals("")) return rowcount[0];

        String sql = "select count(*)  as count from " + tableName + "";
        search(sql, null, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                rowcount[0] = GetCursorInt(cursor, "count");
            }
        });

        return rowcount[0];
    }

    //删除id
    public void delete(int id) {
        try {
            String whereClause = "id=?";
            String[] whereArgs = {String.valueOf(id)};
            db.delete(tableName, whereClause, whereArgs);
            SubeiLogs.e(tag, "delete成功---" + id);

        } catch (Exception ex) {
            SubeiLogs.e(tag, "delete失败---" + ex.getMessage());
        }
    }

    public void deleteBatchByWhereStr(String whereClause) {
        try {
            db.delete(tableName, whereClause, null);
            SubeiLogs.d(tag, "deleteBatch成功---" + whereClause);

        } catch (Exception ex) {
            SubeiLogs.e(tag, "deleteBatch失败---" + ex.getMessage());
        }
    }

    //删除id
    public void deleteBatch(int id) {
        try {
            String whereClause = "id<=?";
            String[] whereArgs = {String.valueOf(id)};
            db.delete(tableName, whereClause, whereArgs);
            SubeiLogs.d(tag, "deleteBatch成功---" + id);

        } catch (Exception ex) {
            SubeiLogs.e(tag, "deleteBatch失败---" + ex.getMessage());
        }
    }

    //删除all
    public void deleteAll() {
        try {
            db.delete(tableName, "", null);
            SubeiLogs.d(tag, "deleteAll成功---");
        } catch (Exception ex) {
            SubeiLogs.e(tag, "deleteAll失败---" + ex.getMessage());
        }
    }

    /////////////////////////////////////////////

    public <T> List<T> GetRows(Class<T> tClass) {

        String sql = "select * from " + tableName + " limit 0,100";

        List<T> rows = new ArrayList<T>();

        search(sql, null, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                rows.add(cursor2Entity(tClass, cursor));
            }
        });
        return rows;
    }

    public <T> List<T> GetRows(Class<T> tClass, int PageSize, int PageIndex, String WhereStr, String OrderBy) {

        if (PageSize < 50) PageSize = 50;
        if (PageIndex < 0) PageIndex = 0;

        String sqlOrder = OrderBy.trim().equals("") ? "" : " Order By " + OrderBy;
        String sqlWhereStr = WhereStr.trim().equals("") ? "" : " where " + WhereStr;
        String sql = "select * from " + tableName + sqlWhereStr + sqlOrder + " limit " + (PageIndex * PageSize) + "," + ((PageIndex + 1) * PageSize);

        List<T> rows = new ArrayList<T>();

        search(sql, null, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                rows.add(cursor2Entity(tClass, cursor));
            }
        });
        return rows;
    }

    public <T> T GetRow(Class<T> tClass, int id) {

        String sql = "select * from " + tableName + " where id=?";

        T t = null;
        search(sql, new String[]{id + ""}, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                T t = cursor2Entity(tClass, cursor);
            }
        });
        return t;
    }

    public <T> void AddOrUpdate(List<T> rows) {
        for (T row : rows) {
            AddOrUpdate(row);
        }
    }

    public <T> void AddOrUpdate(T row) {

        int id = 0;
        try {
            Field[] arrField = row.getClass().getFields();
            for (Field f : arrField) {
                //
                if (f.isAccessible() == false) {
                    f.setAccessible(true);
                }
                if (f.getName().toLowerCase().equals("id")) {
                    id = f.getInt(row);
                    break;
                }
            }
        } catch (Exception ex) {
        }

        //实例化常量值
        ContentValues cValue = translate2ContentValues(row);
        if (id == 0)
            insertValues(cValue);
        else
            updateValues(id, cValue);
    }

    //////////////////////////////////////////////////

    private static <T> ContentValues translate2ContentValues(T bean) {
        ContentValues cv = new ContentValues();

        Field[] arrField = bean.getClass().getFields();
        try {
            for (Field f : arrField) {
                //
                if (f.isAccessible() == false) {
                    f.setAccessible(true);
                }
                String name = f.getName();
                Object value = f.get(bean);
                //Log.i("数据转换---" + bean.getClass().getName(), "name:" + name + " " + String.valueOf(value));

                if (name.toLowerCase().equals("id")) {
                    continue;
                }

                //Byte
                if (value instanceof Byte) {
                    cv.put(name, (Byte) value);
                }
                //Short
                else if (value instanceof Short) {
                    cv.put(name, (Short) value);
                }
                //Integer
                else if (value instanceof Integer) {
                    cv.put(name, (Integer) value);
                }
                //Long
                else if (value instanceof Long) {
                    cv.put(name, (Long) value);
                }
                //String
                else if (value instanceof String) {
                    cv.put(name, (String) value);
                }
                //byte[]
                else if (value instanceof byte[]) {
                    cv.put(name, (byte[]) value);
                }
                //Boolean
                else if (value instanceof Boolean) {
                    cv.put(name, (Boolean) value);
                }
                //Float
                else if (value instanceof Float) {
                    cv.put(name, (Float) value);
                }
                //Double
                else if (value instanceof Double) {
                    cv.put(name, (Double) value);
                }
            }
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        return cv;
    }

    private static <T> T cursor2Entity(Class<T> tClass, Cursor cursor) {
        T bean = null;
        try {
            bean = tClass.newInstance();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        if (cursor.isBeforeFirst()) {
            cursor.moveToFirst();
        }
        Field[] arrField = tClass.getFields();
        try {
            for (Field f : arrField) {
                String columnName = f.getName();
                if (columnName.equals("ID")) {
                    int i = 0;
                }
                int columnIdx = cursor.getColumnIndex(columnName);
                if (columnIdx != -1) {
                    if (f.isAccessible()) {
                        f.setAccessible(true);
                    }
                    Class<?> type = f.getType();
                    //byte
                    if (type == byte.class) {
                        f.set(bean, (byte) cursor.getShort(columnIdx));
                    }
                    //short
                    else if (type == short.class) {
                        f.set(bean, cursor.getShort(columnIdx));
                    }
                    //int
                    else if (type == int.class) {
                        f.set(bean, cursor.getInt(columnIdx));
                    }
                    //long
                    else if (type == long.class) {
                        f.set(bean, cursor.getLong(columnIdx));
                    }
                    //String
                    else if (type == String.class) {
                        f.set(bean, cursor.getString(columnIdx));
                    }
                    //byte[]
                    else if (type == byte[].class) {
                        f.set(bean, cursor.getBlob(columnIdx));
                    }
                    //boolean
                    else if (type == boolean.class) {
                        f.set(bean, cursor.getInt(columnIdx) == 1);
                    }
                    //float
                    else if (type == float.class) {
                        f.set(bean, cursor.getFloat(columnIdx));
                    }
                    //double
                    else if (type == double.class) {
                        f.set(bean, cursor.getDouble(columnIdx));
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        return bean;
    }

}
