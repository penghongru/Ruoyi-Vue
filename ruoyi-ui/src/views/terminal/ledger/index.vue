<template>
  <div class="app-container home">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <svg class="icon svg-icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" width="16" height="16">
          <path d="M160 896H96V128a64 64 0 0 1 64-64h384a64 64 0 0 1 64 64v768h-64V128H160v768zM864 480h64v416h-64zM80 960a32 32 0 0 1 0-64H928a32 32 0 0 1 0 64H80z" fill="#fff"></path>
          <path d="M971.648 482.176a32 32 0 0 1-23.296 59.648L564.16 391.84a32 32 0 0 1 23.264-59.616l384.256 149.952zM704.384 586.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM704.384 714.016a32 32 0 1 1 0 64h-128.64a32 32 0 0 1 0-64h128.64zM320 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 352a32 32 0 0 1-64 0V288a32 32 0 0 1 64 0v64zM448 352a32 32 0 1 1-64 0V288a32 32 0 1 1 64 0v64zM448 576a32 32 0 0 1-64 0v-64a32 32 0 0 1 64 0v64zM320 928H256v-213.984h201.6V928h-64v-149.984H320z" fill="#fff"></path>
        </svg>
        <span class="ml-10">称重入库台账</span>
      </div>
      <div class="d-fr">
        <div class="pr-15">
          <Ledger selected="t1" />
        </div>
        <div class="w100 mt-15">
          <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
            <!-- <el-form-item label="包装查询" prop="flag">
              <el-select v-model="queryParams.type" placeholder="请选择包装查询" clearable>
                <el-option
                  v-for="dict in dict.type.packaging_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item> -->
            <el-form-item label="选择废物" prop="defFlag">
              <el-select v-model="queryParams.wasteId" placeholder="选择废物名称" clearable>
                <el-option
                  v-for="waste in wasteList"
                  :key="waste.id"
                  :label="waste.name"
                  :value="waste.id"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="创建时间" prop="defFlag">
              <el-date-picker
                v-model="generateDate"
                type="daterange"
                align="right"
                unlink-panels
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                value-format="yyyy-MM-dd"
                :picker-options="pickerOptions">
              </el-date-picker>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
              <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
          <el-row :gutter="10" class="mb8" v-if="false">
            <el-col :span="1.5">
              <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                  type="primary"
                  plain
                  icon="el-icon-plus"
                  size="mini"
                  @click="handleAdd"
                  v-hasPermi="['basic:WarehouseRecord:add']"
              >新增</el-button>
            </el-col>
            <!-- <el-col :span="1.5">
              <el-button
                  type="success"
                  plain
                  icon="el-icon-edit"
                  size="mini"
                  :disabled="single"
                  @click="handleUpdate"
                  v-hasPermi="['basic:WarehouseRecord:edit']"
              >修改</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                  type="danger"
                  plain
                  icon="el-icon-delete"
                  size="mini"
                  :disabled="multiple"
                  @click="handleDelete"
                  v-hasPermi="['basic:WarehouseRecord:remove']"
              >删除</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                  type="warning"
                  plain
                  icon="el-icon-download"
                  size="mini"
                  @click="handleExport"
                  v-hasPermi="['basic:WarehouseRecord:export']"
              >导出</el-button>
            </el-col> -->
          </el-row>

          <el-table v-loading="loading" :data="WarehouseRecordList" @selection-change="handleSelectionChange" @row-click="onRowClick" :height="cardHeight">
            <el-table-column label="序号" align="center" width="80" prop="id" />
            <el-table-column label="废物类别" align="center">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.name }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="废物代码" align="center">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.bigNo }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="废物名称" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <span v-for="(item, idx) in wasteList" v-if="item.id === scope.row.wasteId">
                  {{ item.type }}
                </span>
              </template>
            </el-table-column>
            <!-- <el-table-column label="产品设施" align="center" prop="flag" /> -->
            <el-table-column label="贮存设施" align="center" prop="storageName" />
            <el-table-column label="废物重量" align="center">
              <template slot-scope="scope">
                {{ scope.row.weight }}{{ scope.row.unit }}
              </template>
            </el-table-column>
            <el-table-column label="入库日期" align="center">
              <template slot-scope="scope">
                {{ scope.row.updateTime.substr(0, 16) }}
              </template>
            </el-table-column>

            <el-table-column label="操作" align="center" width="220" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <!-- <el-button
                  @click="clickCancel(scope.row)"
                  size="mini"
                  type="text"
                >取消称重</el-button> -->
                <el-button
                  @click="clickInfo(scope.row)"
                  size="mini"
                  type="text"
                >查看详情</el-button>
                <el-button
                  @click="clickPrint(scope.row)"
                  size="mini"
                  type="text"
                >标签补打</el-button>
              </template>
            </el-table-column>
          </el-table>

          <el-row :gutter="20" v-if="multipleSelect">
            <el-col :span="1.5" :offset="22" style="margin-top: 20px">
              <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
            </el-col>
          </el-row>

          <pagination
              v-if="!multipleSelect"
              v-show="total>0"
              :total="total"
              layout="sizes, prev, pager, next"
              :page.sync="queryParams.pageNum"
              :limit.sync="queryParams.pageSize"
              @pagination="getList"
          />

          <el-dialog title="打印设置" :visible.sync="printObj.isOpen" width="780px" append-to-body>
            <div class="w100 t-c">
              <!-- <el-button :type="printObj.printType === '1' ? 'primary' : 'default'" @click="printObj.printType = '1'">100*100</el-button>
              <el-button :type="printObj.printType === '2' ? 'primary' : 'default'" @click="printObj.printType = '2'">150*150</el-button> -->
              <el-button :type="printObj.printType === '3' ? 'primary' : 'default'" @click="printObj.printType = '3'">200*200</el-button>
            </div>

            <div class="t-c" v-if="printObj.image" style="margin-top: 30px;">
              <img :src="printObj.image" style="width: 600px;" />
            </div>

            <div slot="footer" class="dialog-footer">
              <el-button @click="printObj.isOpen = false">取 消</el-button>
              <el-button type="primary" @click="printImage">打 印</el-button>
            </div>
          </el-dialog>

          <el-dialog title="详情" :visible.sync="open" width="780px" append-to-body>

            <table class="kk-table w100">
              <tr>
                <th style="width: 110px;">序号</th>
                <td style="width: 260px;">{{ form.id }}</td>
                <th style="width: 110px;"></th>
                <td style="width: 260px;"></td>
              </tr>
              <tr>
                <th>废物类别</th>
                <td>
                  <span v-for="(item, idx) in wasteList" v-if="item.id === form.wasteId">
                    {{ item.name }}
                  </span>
                </td>
                <th>废物代码</th>
                <td>
                  <span v-for="(item, idx) in wasteList" v-if="item.id === form.wasteId">
                    {{ item.bigNo }}
                  </span>
                </td>
              </tr>
              <tr>
                <th>废物名称</th>
                <td>
                  <span v-for="(item, idx) in wasteList" v-if="item.id === form.wasteId">
                    {{ item.type }}
                  </span>
                </td>
                <th>贮存设施</th>
                <td>
                  {{ form.storageName }}
                </td>
              </tr>
              <tr>
                <th>废物重量</th>
                <td>
                  {{ form.weight }}
                  {{ form.unit }}
                </td>
                <th></th>
                <td>
                </td>
              </tr>
            </table>

          </el-dialog>

          <!-- 添加或修改平台配置对话框 -->
          <el-dialog :title="title" width="680px" append-to-body>
            <el-form ref="form" :model="form" :rules="rules" label-width="120px">
              <el-row :gutter="20">
                <el-col :span="24">
                  <el-form-item label="平台" prop="flag">
                    <el-button-group>
                      <el-button @click="form.flag = flag" :type="form.flag === flag ? 'primary' : 'default'" v-for="(flag, idx) in flagList" :key="'flag-' + idx">
                        {{ flag }}
                      </el-button>
                    </el-button-group>
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="平台配置信息">
                    <div class="box" style="width: 445px;">
                      <template v-if="form.flag === '浙江'">
                        <el-form-item label="Tp Open Id" prop="tpOpenId">
                          <el-input v-model="form.content.tpOpenId" placeholder="请输入Tp Open Id" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Tpw User Name" prop="tpwUserName">
                          <el-input v-model="form.content.tpwUserName" placeholder="请输入Tpw User Name" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Bci Open Id" prop="bciOpenId">
                          <el-input v-model="form.content.bciOpenId" placeholder="请输入Bci Open Id" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Bci Name" prop="bciName">
                          <el-input v-model="form.content.bciName" placeholder="请输入Bci Name" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '江西' || form.flag === '湖南' || form.flag === '安徽'">
                        <el-form-item label="Token" prop="token">
                          <el-input v-model="form.content.token" placeholder="请输入Token" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="Ent Id" prop="entId">
                          <el-input v-model="form.content.entId" placeholder="请输入Ent Id" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '广东'">
                        <el-form-item label="Token" prop="token">
                          <el-input v-model="form.content.token" placeholder="请输入Token" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="key" prop="key">
                          <el-input v-model="form.content.key" placeholder="请输入Key" style="width: 300px;" />
                        </el-form-item>
                      </template>

                      <template v-if="form.flag === '湖北'">
                        <el-form-item label="key" prop="key">
                          <el-input v-model="form.content.key" placeholder="请输入key" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="iv" prop="iv">
                          <el-input v-model="form.content.iv" placeholder="请输入iv" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="account" prop="account">
                          <el-input v-model="form.content.account" placeholder="请输入account" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="compName" prop="compName">
                          <el-input v-model="form.content.compName" placeholder="请输入公司名称" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="creditCode" prop="creditCode">
                          <el-input v-model="form.content.creditCode" placeholder="请输入CreditCode" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="csssjbr" prop="csssjbr">
                          <el-input v-model="form.content.csssjbr" placeholder="请输入csssjbr" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="zcssjbr" prop="zcssjbr">
                          <el-input v-model="form.content.zcssjbr" placeholder="请输入zcssjbr" style="width: 300px;" />
                        </el-form-item>
                        <el-form-item label="ysbmjbr" prop="ysbmjbr">
                          <el-input v-model="form.content.ysbmjbr" placeholder="请输入ysbmjbr" style="width: 300px;" />
                        </el-form-item>
                      </template>
}
                    </div>

                  </el-form-item>
                </el-col>
                <!-- <el-col :span="6">
                  <el-form-item label="当前使用平台" prop="defFlag">
                    <el-input v-model="form.defFlag" placeholder="请输入当前使用平台" />
                  </el-form-item>
                </el-col> -->
              </el-row>
            </el-form>
            <div slot="footer" class="dialog-footer">
              <el-button type="primary" @click="submitForm">确 定</el-button>
              <el-button @click="cancel">取 消</el-button>
            </div>
          </el-dialog>
      </div>
    </div>
  </el-card>
</div>
</template>

<script>
import { Ledger } from '@/components/Navbar'
import { listWaste } from '@/api/business/waste'
import { imagePrint, cut } from '@/api/business/print'
import { listWarehouseRecord, getWarehouseRecord, delWarehouseRecord, addWarehouseRecord, updateWarehouseRecord } from "@/api/business/warehouseRecord";
import { currentConfig } from "@/api/basic/config"
import { getUserProfile } from "@/api/system/user"
import { generateImages } from '@/utils/image'
import axios from 'axios'
import { getToken } from "@/utils/auth";
import { labelPrint } from '@/api/platform/action'

export default {
  name: "WarehouseRecord",
  dicts: ['packaging_type'],
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    multipleSelect: {
      type: Boolean,
      default: false,
    },
  },
  components: {
    Ledger
  },
  data() {
    return {
      cardHeight: window.innerHeight - 375,
      uploadFileUrl: process.env.VUE_APP_BASE_API + "common/upload",
      selection: [],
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
      user: {},
      wasteList: [],
      configObj: {},
      // 平台配置表格数据
      WarehouseRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      generateDate: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        // type: 0,
        status: 1,
        content: null,
        defFlag: null,
      },
      pickerOptions: {
        shortcuts: [{
          text: '最近一周',
          onClick(picker) {
            const end = new Date();
            const start = new Date();
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 7);
            picker.$emit('pick', [start, end]);
          }
        }, {
          text: '最近一个月',
          onClick(picker) {
            const end = new Date();
            const start = new Date();
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 30);
            picker.$emit('pick', [start, end]);
          }
        }, {
          text: '最近三个月',
          onClick(picker) {
            const end = new Date();
            const start = new Date();
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 90);
            picker.$emit('pick', [start, end]);
          }
        }]
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      flagList: ['浙江', '江西', '湖南', '安徽', '广东', '上海', '湖北', '山东'],
      printObj: {
        isOpen: false,
        printType: '1',
        image: '',
        row: {},
        data: {}
      }
    };
  },
  created() {
    this.getUser()
    this.getConfig()
    this.getListWaste()
    this.getList();
  },
  methods: {
    getUser() {
      getUserProfile().then(response => {
        this.user = response.data;
      });
    },
    /** 查询平台配置列表 */
    getConfig() {
      this.loading = true;
      currentConfig().then(response => {
        response.data.content = JSON.parse(response.data.content)
        this.configObj = response.data;
      });
    },
    getListWaste () {
      listWaste({ pageSize: 500 }).then(response => {
        console.log(response)
        this.wasteList = response.rows
      })
    },
    /** 查询平台配置列表 */
    getList() {
      this.loading = true;
      if (this.generateDate.length === 2) {
        this.queryParams.params = {}
        this.queryParams.params.beginGenerateDate = this.generateDate[0]
        this.queryParams.params.endGenerateDate = this.generateDate[1]
      } else {
        this.queryParams.params = null
      }
      listWarehouseRecord(this.queryParams).then(response => {
        this.WarehouseRecordList = response.rows;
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
        flag: null,
        content: {},
        defFlag: null,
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
      this.selection = selection;
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    onRowClick(row){
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect',row)
    },
    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加平台配置";
    },
    clickInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getWarehouseRecord(id).then(response => {
        this.form = response.data;
        this.open = true;
      })
    },
    clickPrint(row) {
      this.printObj.isOpen = true
      this.printObj.image = ''
      this.printObj.row = row
      const id = row.id || this.ids

      if (this.configObj.flag === '安徽' || this.configObj.flag === '山东') {
        labelPrint(id).then(response => {
          response.data = JSON.parse(response.data)
          response.data.data.weight = parseFloat(response.data.data.amount)
          response.data.data.wasteName = response.data.data.chemName
          response.data.data.uploadInfo = {}
          response.data.data.uploadInfo.qrCode = response.data.data.qrCode
          response.data.data.uploadInfo.szsbm = response.data.data.packageCode
          response.data.data.createTime = response.data.data.produceTime

          this.printObj.data = response.data.data

          var waste = {}
          waste.type = response.data.data.chemName
          waste.bigNo = response.data.data.type
          waste.littleNo = response.data.data.code
          waste.pattern = response.data.data.pattern
          waste.dangerFeature = response.data.data.dangerousSituation
          waste.mainComponents = response.data.data.ingredient
          waste.emergencyMeasure = response.data.data.harmfulComponents
          waste.dangerous = response.data.data.safeMeasures
          var image = generateImages(this.configObj.flag, this.printObj.printType, this.printObj.data, waste, this.configObj.content.enterprise, this.printObj.data.link + '/' + this.printObj.data.tel)
          this.printObj.image = image
        })
      } else {
        getWarehouseRecord(id).then(response => {
          this.printObj.data = response.data
          this.getPrintImage()
        })
      }
    },
    getPrintImage () {
      try {
        var isIn = false
        for (var idx in this.wasteList) {
          if (this.wasteList[idx].id === this.printObj.data.wasteId) {

            isIn = true
            // console.log(this.configObj)
            // console.log(this.wasteList[idx].id)
            // console.log(this.wasteList[idx].dangerous)
            var image = generateImages(this.configObj.flag, this.printObj.printType, this.printObj.data, this.wasteList[idx], this.configObj.content.enterprise, this.user.nickName + '/' + this.user.phonenumber)
            this.printObj.image = image
          }
        }
        if (!isIn) {
          this.$modal.msgError("获取打印配置失败，检查系统是否存在该危废类别：" + this.printObj.data.wasteId);
        }
      } catch (error) {
        this.$modal.msgError("打印失败：" + error);
      }
    },
    convertBase64ToFile(base64) {
      const [metadata, base64Data] = base64.split(',');
      const mimeType = metadata.split(';')[0].split(':')[1]; // 获取 MIME 类型
      const byteCharacters = atob(base64Data); // 解码 Base64
      const byteArrays = [];

      // 将 Base64 解码为二进制数据
      for (let offset = 0; offset < byteCharacters.length; offset += 1024) {
        const slice = byteCharacters.slice(offset, offset + 1024);
        const byteNumbers = new Array(slice.length);
        for (let i = 0; i < slice.length; i++) {
          byteNumbers[i] = slice.charCodeAt(i);
        }
        const byteArray = new Uint8Array(byteNumbers);
        byteArrays.push(byteArray);
      }

      // 创建 File 对象
      const file = new File(byteArrays, 'image.png', { type: mimeType });
      return file; // 将文件存储在 data 中
    },
    printImage () {
      const formData = new FormData();
      formData.append('file', this.convertBase64ToFile(this.printObj.image));

      try {
        var that = this
        // 使用 Axios 发送 POST 请求上传文件
        axios.post(this.uploadFileUrl, formData, {
          headers: {
            'Authorization': "Bearer " + getToken(),
          },
        }).then(response => {
          console.log('文件上传成功:', response.data.fileName);
          that.postPrint(response.data.fileName)
        })
      } catch (error) {
        this.$modal.msgError("打印图片上传失败，无法打印。请联系管理员");
      }
    },
    postPrint (path) {
      imagePrint(0, path).then(response => {
        cut().then(response => {})
      })
    },
    clickCancel(row) {
      var postData = {}
      postData.id = row.id
      postData.status = 0
      updateWarehouseRecord(postData).then(response => {
        this.$modal.msgSuccess("取消成功");
        this.getList();
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getWarehouseRecord(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改平台配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          var postData = JSON.parse(JSON.stringify(this.form))
          postData.content = JSON.stringify(postData.content)

          if (this.form.id != null) {
            updateWarehouseRecord(postData).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addWarehouseRecord(postData).then(response => {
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
      this.$modal.confirm('是否确认删除平台配置编号为"' + ids + '"的数据项？').then(function() {
        return delWarehouseRecord(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('basic/WarehouseRecord/export', {
        ...this.queryParams
      }, `WarehouseRecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
