package com.subei.tools.SubeiDb.base;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.subei.subei_tools.commonLog.SubeiLogs;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class SubeiSqlite extends SQLiteOpenHelper {

    private static final String TAG_DB = "SubeiSqlite";
    private static final String db_name = "SubeiDevice.db"; // 数据库名称
    private static final int version = 15; // 数据库版本

    private static SubeiSqlite mInstance;

    public synchronized static SubeiSqlite getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new SubeiSqlite(context);
        }
        return mInstance;
    }

    public SubeiSqlite(Context context) {
        super(context, db_name, null, version);
    }

    //该方法没有数据库存在才会执行
    public void onCreate(SQLiteDatabase db) {

        //没有数据库打印日记
        SubeiLogs.i(TAG_DB, "没有数据库,创建数据库");

    }

    //数据库存更新才会执行
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        SubeiLogs.i(TAG_DB, "数据库更新检查--" + oldVersion + "---" + newVersion);

        if (oldVersion < 12) {
            SubeiLogs.i(TAG_DB, "数据库更新成功--" + oldVersion + "---" + newVersion);
        }

    }

    /////////////////////////////////////////////////////////

    /**
     * 如果没传表明的话，默认使用类名作为表明
     *
     * @param clazz 实体类
     * @return
     */
    public static <T> String createTable(Class<T> clazz) {
        return createTable(clazz, clazz.getSimpleName());
    }

    /**
     * 真正的建表方法
     *
     * @param clazz     实体类
     * @param tableName 表明
     * @return sql建表语句
     */
    public static <T> String createTable(Class<T> clazz, String tableName) {

        //实例化一个容器，用来拼接sql语句
        StringBuffer sBuffer = new StringBuffer();
        //sql语句，第一个字段为_ID 主键自增，这是通用的，所以直接写死
        sBuffer.append("create table if not exists " + tableName + " " + "(ID INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,");
        //得到实体类中所有的公有属性
        Field[] fields = clazz.getFields();
        //遍历所有的公有属性
        for (Field field : fields) {
            //如果属性不为_id的话，说明是新的字段
            if (!field.getName().toLowerCase().equals("id")) {
                //得到属性的基本数据类型
                String type = field.getType().getSimpleName();
                //如果是String类型的属性，就把字段类型设置为TEXT
                if (type.equals("String")) {
                    sBuffer.append(field.getName() + " TEXT,");
                    //如果是int类型的属性，就把字段类型设置为INTEGER
                }
                //
                else if (type.equals("int") || type.equals("long")) {
                    sBuffer.append(field.getName() + " INTEGER,");
                }
                //
                else if (type.equals("double")) {
                    sBuffer.append(field.getName() + " REAL,");
                }
            }
        }

        //将最后的逗号删除
        sBuffer.deleteCharAt(sBuffer.length() - 1);
        //替换成); 表明sql语句结束
        sBuffer.append(");");
        //返回这条sql语句
        return sBuffer.toString();
    }

    /**
     * 真正的建表方法
     *
     * @param clazz     实体类
     * @param tableName 表明
     * @return sql建表语句
     */
    public static <T> List<String> updateTable(Class<T> clazz, String tableName, List<String> tableColumns) {

        List<String> listSql = new ArrayList<>();

        //得到实体类中所有的公有属性
        Field[] fields = clazz.getFields();
        //遍历所有的公有属性
        for (Field field : fields) {
            //如果属性不为_id的话，说明是新的字段
            if (!field.getName().equals("id")) {

                boolean b = false;
                for (String col : tableColumns) {
                    if (col.toLowerCase().equals(field.getName().toLowerCase())) {
                        b = true;
                        break;
                    }
                }
                if (b) continue;

                //得到属性的基本数据类型
                String type = field.getType().getSimpleName();

                //如果是String类型的属性，就把字段类型设置为TEXT
                if (type.equals("String")) {
                    type = " TEXT";
                } else if (type.equals("int") || type.equals("long")) {
                    type = " INTEGER";
                }
                else if (type.equals("double")) {
                    type = " REAL";
                }

                String sql = "ALTER TABLE " + tableName + " add COLUMN " + field.getName() + " " + type;
                Log.w(TAG_DB, "字段修改---" + sql);
                listSql.add(sql);
            }
        }

        return listSql;
    }

    /////////////////////////////////////////////////////////

    /**
     * 执行 sql 语句
     *
     * @param sql
     * @return
     */
    public static void execSql(SQLiteDatabase db, String sql) {
        try {
            db.execSQL(sql);
            SubeiLogs.w(TAG_DB, "数据库更新成功--" + sql);
        } catch (Exception ex) {
            SubeiLogs.e(TAG_DB, "数据库更新出错--" + sql + "---" + ex.getMessage());
        }
    }

    //查询
    public static boolean search(SQLiteDatabase db, String sql, String[] param, Callback callback) {

        Cursor cursor = null;

        try {

            //查询获得游标
            cursor = db.rawQuery(sql, param);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    callback.onSearch(cursor);
                }
            }

            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

    }

    //检查表是否存在
    public static boolean IsExistTable(SQLiteDatabase db, String tableName) {

        final boolean[] result = {false};

        String sql = "select count(*)  as count from sqlite_master where type='table' and name = ? ";
        search(db, sql, new String[]{tableName}, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                int count = cursor.getInt(cursor.getColumnIndex("count"));
                result[0] = (count > 0);
            }
        });

        return result[0];
    }

    //获得表的所有字段
    public static List<String> GetTableField(SQLiteDatabase db, String tableName) {

        List<String> fieldNames = new ArrayList<>();

        String sql = "pragma table_info('" + tableName + "')";
        search(db, sql, null, new Callback() {
            @Override
            public void onSearch(Cursor cursor) {
                fieldNames.add(cursor.getString(cursor.getColumnIndex("name")));
            }
        });

        return fieldNames;
    }

    ///////////////////////////////////////////////////////////


}
