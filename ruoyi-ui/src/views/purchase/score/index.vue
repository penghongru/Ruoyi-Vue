<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="160px">
      <el-form-item label="采购单号" prop="contractNo">
        <el-input
            v-model="queryParams.contractNo"
            placeholder="请输入采购单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <el-input
            v-model="queryParams.supplierName"
            placeholder="请输入供应商"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="货物质量评分" prop="goodsQuality">
        <el-input
            v-model="queryParams.goodsQuality"
            placeholder="请输入货物质量评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱设备评分" prop="packingEquipment">
        <el-input
            v-model="queryParams.packingEquipment"
            placeholder="请输入装箱设备评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱速度评分" prop="packingSpeed">
        <el-input
            v-model="queryParams.packingSpeed"
            placeholder="请输入装箱速度评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装箱人员配合程度评分" prop="cooperationLoadingPersonnel">
        <el-input
            v-model="queryParams.cooperationLoadingPersonnel"
            placeholder="请输入装箱人员配合程度评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="装货诚信度评分" prop="loadingIntegrity">
        <el-input
            v-model="queryParams.loadingIntegrity"
            placeholder="请输入装货诚信度评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="监装业务人员食宿评分" prop="foodAndAccommodation">
        <el-input
            v-model="queryParams.foodAndAccommodation"
            placeholder="请输入监装业务人员食宿评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="综合评分" prop="overallRating">
        <el-input
            v-model="queryParams.overallRating"
            placeholder="请输入综合评分"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评价人" prop="appraiserName">
        <el-input
            v-model="queryParams.appraiserName"
            placeholder="请输入评价人"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleAdd"
            v-hasPermi="['purchase:score:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['purchase:score:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['purchase:score:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['purchase:score:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="scoreList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="采购单号" align="center" prop="contractNo"/>
      <el-table-column label="供应商" align="center" prop="supplierName"/>
      <el-table-column label="货物质量评分" align="center" prop="goodsQuality"/>
      <el-table-column label="装箱设备评分" align="center" prop="packingEquipment"/>
      <el-table-column label="装箱速度评分" align="center" prop="packingSpeed"/>
      <el-table-column label="装箱人员配合程度评分" align="center" prop="cooperationLoadingPersonnel"/>
      <el-table-column label="装货诚信度评分" align="center" prop="loadingIntegrity"/>
      <el-table-column label="监装业务人员食宿评分" align="center" prop="foodAndAccommodation"/>
      <el-table-column label="综合评分" align="center" prop="overallRating"/>
      <el-table-column label="评价" align="center" prop="evaluate"/>
      <el-table-column label="评价人" align="center" prop="appraiserName"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['purchase:score:edit']"
          >修改
          </el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['purchase:score:remove']"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改采购评分对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="160px">
        <el-form-item label="采购单号" prop="contractNo">
          <template>
            <section class="p-10">
              <el-select v-model="form.contractNo" placeholder="请选择采购单号" filterable
                         :filter-method="purchaseFormFilter" @change="onPurchaseFormSelect">
                <el-option v-for="item in purchaseFormList" :key="item.id" :label="item.supplierName"
                           :value="item.id">
                  <div>{{ item.contractNo }} - {{ item.supplierName }}</div>
                </el-option>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="供应商" prop="supplierName">
          <el-input v-model="form.supplierName" placeholder="请输入供应商" :disabled="true"/>
        </el-form-item>
        <el-form-item label="货物质量评分" prop="goodsQuality">
          <el-input v-model="form.goodsQuality" placeholder="请输入货物质量评分"/>
        </el-form-item>
        <el-form-item label="装箱设备评分" prop="packingEquipment">
          <el-input v-model="form.packingEquipment" placeholder="请输入装箱设备评分"/>
        </el-form-item>
        <el-form-item label="装箱速度评分" prop="packingSpeed">
          <el-input v-model="form.packingSpeed" placeholder="请输入装箱速度评分"/>
        </el-form-item>
        <el-form-item label="装箱人员配合程度评分" prop="cooperationLoadingPersonnel">
          <el-input v-model="form.cooperationLoadingPersonnel" placeholder="请输入装箱人员配合程度评分"/>
        </el-form-item>
        <el-form-item label="装货诚信度评分" prop="loadingIntegrity">
          <el-input v-model="form.loadingIntegrity" placeholder="请输入装货诚信度评分"/>
        </el-form-item>
        <el-form-item label="监装业务人员食宿评分" prop="foodAndAccommodation">
          <el-input v-model="form.foodAndAccommodation" placeholder="请输入监装业务人员食宿评分"/>
        </el-form-item>
        <el-form-item label="综合评分" prop="overallRating">
          <el-input v-model="form.overallRating" placeholder="请输入综合评分"/>
        </el-form-item>
        <el-form-item label="评价" prop="evaluate">
          <el-input v-model="form.evaluate" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="评价人" prop="appraiserName">
          <template>
            <section class="p-10">
              <el-select v-model="form.appraiserName" placeholder="请选择评价人" filterable
                         :filter-method="dataFilter">
                <el-option v-for="item in userList" :key="item.userId" :label="item.nickName" :value="item.nickName"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listScore, getScore, delScore, addScore, updateScore} from "@/api/purchase/score";
import {listForm} from "@/api/purchase/form";
import {searchUserByName} from "@/api/system/user";

export default {
  name: "Score",
  data() {
    return {
      purchaseFormList: [],
      userList: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 采购评分表格数据
      scoreList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        contractNo: null,
        supplierName: null,
        goodsQuality: null,
        packingEquipment: null,
        packingSpeed: null,
        cooperationLoadingPersonnel: null,
        loadingIntegrity: null,
        foodAndAccommodation: null,
        overallRating: null,
        evaluate: null,
        appraiserName: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        contractNo: [
          {required: true, message: "采购单号不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
    this.getUserList('');
    this.getPurchaseFormList('');
  },
  methods: {
    onPurchaseFormSelect(data) {
      this.purchaseFormList.forEach(purchaseForm => {
        if (purchaseForm.id === data) {
          this.form.contractNo = purchaseForm.contractNo
          this.form.supplierId = purchaseForm.supplier;
          this.form.supplierName = purchaseForm.supplierName;
        }
      })
    },
    purchaseFormFilter(val) {
      this.form.contractNo = val;
      this.getPurchaseFormList(val);
    },
    dataFilter(val) {
      this.form.responsibleName = val;
      this.getUserList(val)
    },
    // 获取用户列表
    getUserList(name) {
      searchUserByName(name).then(res => {
        this.userList = res.data;
      })
    },
    /** 查询采购单数据 **/
    getPurchaseFormList(keyword) {
      listForm({
        contractNo: keyword
      }).then(res => {
        this.purchaseFormList = res.rows;
      })
    },
    /** 查询采购评分列表 */
    getList() {
      this.loading = true;
      listScore(this.queryParams).then(response => {
        this.scoreList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        contractNo: null,
        supplierId: null,
        supplierName: null,
        goodsQuality: null,
        packingEquipment: null,
        packingSpeed: null,
        cooperationLoadingPersonnel: null,
        loadingIntegrity: null,
        foodAndAccommodation: null,
        overallRating: null,
        evaluate: null,
        appraiserId: null,
        appraiserName: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加采购评分";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getScore(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购评分";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        this.userList.forEach(user => {
          if (user.nickName === this.form.responsibleName) {
            this.form.responsible = user.userId;
          }
        })
        if (valid) {
          if (this.form.id != null) {
            updateScore(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addScore(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除采购评分编号为"' + ids + '"的数据项？').then(function () {
        return delScore(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/score/export', {
        ...this.queryParams
      }, `score_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
