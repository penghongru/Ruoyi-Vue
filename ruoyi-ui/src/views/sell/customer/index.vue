<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人" prop="belong">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="执照到期时间">
        <el-date-picker
          v-model="daterangeLicenseExpiry"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="委托到期时间">
        <el-date-picker
          v-model="daterangeEntrustExpiry"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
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
          v-hasPermi="['sell:customer:add']"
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
          v-hasPermi="['sell:customer:edit']"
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
          v-hasPermi="['sell:customer:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['sell:customer:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customerList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="名称" align="center" prop="name">
        <template slot-scope="scope">
          <div style="color: #4AB7BD;cursor: pointer" @click="displayFinanceUnitInfo(scope.row)">{{ scope.row.name }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="税号" align="center" prop="taxId"/>
      <el-table-column label="信用代码" align="center" prop="creditId"/>
      <el-table-column label="负责人" align="center" prop="principalInfo.userName"/>
      <el-table-column label="业务联系人" align="center" prop="businessContract"/>
      <el-table-column label="业务联系电话" align="center" prop="businessContractTel"/>
      <el-table-column label="业务负责人" align="center" prop="businessPrincipal"/>
      <el-table-column label="业务负责电话" align="center" prop="businessPrincipalTel"/>
      <el-table-column label="对账联系人" align="center" prop="statementContract"/>
      <el-table-column label="对账联系电话" align="center" prop="statementTel"/>
      <el-table-column label="邮箱" align="center" prop="email"/>
      <el-table-column label="传真" align="center" prop="fax"/>
      <el-table-column label="账期" align="center" prop="accountPeriod" />
      <el-table-column label="收货地址" align="center" prop="shipAddress" />
      <el-table-column label="送货片区港口" align="center" prop="portInfo.name" />
      <el-table-column label="授信额度" align="center" prop="creditLine" />
      <el-table-column label="执照到期时间" align="center" prop="licenseExpiry" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.licenseExpiry, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="委托到期时间" align="center" prop="entrustExpiry" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.entrustExpiry, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" min-width="100" fixed="right">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-coffee-cup"
                @click="handleVisited(scope.row)"
                v-hasPermi="['sell:customer:edit']"
              >拜访
              </el-button>
            </el-col>
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['sell:customer:edit']"
              >修改
              </el-button>
            </el-col>
            <el-col :span="8">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['sell:customer:remove']"
              >删除
              </el-button>
            </el-col>
          </el-row>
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

    <!-- 添加或修改销售客户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-divider>销售客户信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="税号" prop="taxId">
              <el-input v-model="form.taxId" placeholder="请输入税号"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="信用代码" prop="creditId">
              <el-input v-model="form.creditId" placeholder="请输入信用代码"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="注册资金" prop="registerCapital">
              <el-input v-model="form.registerCapital" placeholder="请输入注册资金"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="注册地址" prop="registerAddress">
              <el-input v-model="form.registerAddress" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="收款人" prop="collectionName">
              <el-input v-model="form.collectionName" placeholder="请输入收款人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收款账户" prop="collectionAccount">
              <el-input v-model="form.collectionAccount" placeholder="请输入收款账户"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开户行名称" prop="bankName">
              <el-input v-model="form.bankName" placeholder="请输入开户行名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入邮箱"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="业务联系人" prop="businessContract">
              <el-input v-model="form.businessContract" placeholder="请输入业务联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="业务联系电话" prop="businessPrincipal">
              <el-input v-model="form.businessContractTel" placeholder="请输入业务联系电话"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="业务负责人" prop="businessContract">
              <el-input v-model="form.businessPrincipal" placeholder="请输入业务负责人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="业务负责电话" prop="businessPrincipal">
              <el-input v-model="form.businessPrincipalTel" placeholder="请输入业务负责电话"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="对账联系人" prop="statementContract">
              <el-input v-model="form.statementContract" placeholder="请输入对账联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="对账联系电话" prop="statementTel">
              <el-input v-model="form.statementTel" placeholder="请输入对账联系电话"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="传真" prop="fax">
              <el-input v-model="form.fax" placeholder="请输入传真"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开票名称" prop="invoiceName">
              <el-input v-model="form.invoiceName" placeholder="请输入开票名称"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开票税号" prop="invoiceTaxId">
              <el-input v-model="form.invoiceTaxId" placeholder="请输入开票税号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开票电话" prop="invoiceTel">
              <el-input v-model="form.invoiceTel" placeholder="请输入开票电话"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="开票地址" prop="invoiceAddress">
              <el-input v-model="form.invoiceAddress" type="textarea" readonly/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="账期" prop="accountPeriod">
              <el-input v-model="form.accountPeriod" placeholder="请输入账期" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收货地址" prop="shipAddress">
              <el-input v-model="form.shipAddress" placeholder="请输入收货地址" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="送货片区港口" prop="shipPortId">
              <port-select v-model="form.shipPortId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="授信额度" prop="creditLine">
              <el-input v-model="form.creditLine" placeholder="请输入授信额度" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="invoiceTaxId">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="执照到期时间" prop="licenseExpiry">
              <el-date-picker clearable
                              v-model="form.licenseExpiry"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择执照到期时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="委托到期时间" prop="entrustExpiry">
              <el-date-picker clearable
                              v-model="form.entrustExpiry"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择委托到期时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider>图片附件</el-divider>
        <el-row :gutter="20" style="margin-top: 10px">
          <el-col :span="24">
            <image-upload v-model="form.imgUrlList"/>
          </el-col>
        </el-row>
        <el-divider>文件附件</el-divider>
        <el-row :gutter="20" style="margin-top: 10px">
          <el-col :span="24">
            <file-upload v-model="form.fileUrlList"/>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 销售客户信息对话框 -->
    <el-dialog :title="display.title" :visible.sync="display.open" width="60vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <el-form ref="form" :model="form" label-width="120px">
          <el-divider/>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="名称" prop="name">
                <el-input v-model="form.name" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="税号" prop="taxId">
                <el-input v-model="form.taxId" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="信用代码" prop="creditId">
                <el-input v-model="form.creditId" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="注册资金" prop="registerCapital">
                <el-input v-model="form.registerCapital" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="注册地址" prop="registerAddress">
                <el-input v-model="form.registerAddress" type="textarea" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="收款人" prop="collectionName">
                <el-input v-model="form.collectionName" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="收款账户" prop="collectionAccount">
                <el-input v-model="form.collectionAccount" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="开户行名称" prop="bankName">
                <el-input v-model="form.bankName" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="邮箱" prop="email">
                <el-input v-model="form.email" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="业务联系人" prop="businessContract">
                <el-input v-model="form.businessContract" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="业务联系电话" prop="businessPrincipal">
                <el-input v-model="form.businessContractTel" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="业务负责人" prop="businessContract">
                <el-input v-model="form.businessPrincipal" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="业务负责电话" prop="businessPrincipal">
                <el-input v-model="form.businessPrincipalTel" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="对账联系人" prop="statementContract">
                <el-input v-model="form.statementContract" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="对账联系电话" prop="statementTel">
                <el-input v-model="form.statementTel" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="传真" prop="fax">
                <el-input v-model="form.fax" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="开票名称" prop="invoiceName">
                <el-input v-model="form.invoiceName" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="开票税号" prop="invoiceTaxId">
                <el-input v-model="form.invoiceTaxId" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="开票电话" prop="invoiceTel">
                <el-input v-model="form.invoiceTel" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="开票地址" prop="invoiceAddress">
                <el-input v-model="form.invoiceAddress" type="textarea" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="账期" prop="accountPeriod">
                <el-input v-model="form.accountPeriod" placeholder="请输入账期" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="收货地址" prop="shipAddress">
                <el-input v-model="form.shipAddress" placeholder="请输入收货地址" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="送货片区港口" prop="shipPortId">
                <port-select v-model="form.shipPortId" :disable="true"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="授信额度" prop="creditLine">
                <el-input v-model="form.creditLine" placeholder="请输入授信额度" readonly/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="负责人" prop="principalInfo.userName">
                <el-input v-model="form.principalInfo == null ? '': form.principalInfo.userName" readonly/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="执照到期时间" prop="licenseExpiry">
                <el-date-picker clearable :disabled="true"
                                v-model="form.licenseExpiry"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择执照到期时间">
                </el-date-picker>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="委托到期时间" prop="entrustExpiry">
                <el-date-picker clearable :disabled="true"
                                v-model="form.entrustExpiry"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择委托到期时间">
                </el-date-picker>
              </el-form-item>
            </el-col>
          </el-row>
          <el-divider/>
          <el-row :gutter="20">
            <el-col :span="8">
              <div style="font-weight: bold;font-size: 16px;color: rgb(105,100,100);">
                图片附件:多图点击打开左右切换展示
              </div>
            </el-col>
            <el-col :span="16">
              <div style="font-weight: bold;font-size: 16px;color: rgb(105,100,100);">文件附件:</div>
            </el-col>
          </el-row>
          <el-row :gutter="20" style="margin-top: 10px">
            <el-col :span="8">
              <image-preview :src="form.imgUrlList" style="width: 10vw;height: 10vw"/>
            </el-col>
            <el-col :span="16">
              <el-table :data="form.fileList">
                <el-table-column label="文件名称" align="center" prop="name">
                  <template slot-scope="scope">
                    <div style="color: #4AB7BD;cursor: pointer" @click="downloadFile(scope.row)">{{ scope.row.name }}
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="类型" align="center" prop="type"/>
                <el-table-column label="创建者" align="center" prop="createBy"/>
                <el-table-column label="创建时间" align="center" prop="createTime" width="180">
                  <template slot-scope="scope">
                    <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="更新者" align="center" prop="updateBy"/>
                <el-table-column label="更新时间" align="center" prop="updateTime" width="180">
                  <template slot-scope="scope">
                    <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
                  </template>
                </el-table-column>
              </el-table>
            </el-col>
          </el-row>
        </el-form>
      </div>
    </el-dialog>

    <!-- 销售客户拜访记录对话框 -->
    <el-dialog :title="visitRecord.title" :visible.sync="visitRecord.open" width="60vw" append-to-body>
      <div style="width: 100%;height: 100%">
        <customer-visit-record-table v-model="visitRecord.customerId" :dialog="true"/>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCustomer, getCustomer, delCustomer, addCustomer, updateCustomer } from "@/api/sell/customer";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import SupplierTable from "@/components/supplier/SupplierTable.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import CustomerVisitRecordTable from "@/components/Customer/CustomerVisitRecordTable.vue";

export default {
  name: "Customer",
  components: {CustomerVisitRecordTable, PortSelect, SupplierTable, UserSelect},
  data() {
    return {
      visitRecord: {
        open: false,
        customerId: '',
        title: '',
      },
      display: {
        open: false,
        title: '销售客户信息',
      },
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
      // 销售客户表格数据
      customerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 委托到期时间时间范围
      daterangeLicenseExpiry: [],
      // 委托到期时间时间范围
      daterangeEntrustExpiry: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        principal: null,
        name: null,
        licenseExpiry: null,
        entrustExpiry: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        principal: [
          {required: true, message: "负责人不能为空", trigger: "blur"}
        ],
        shipPortId: [
          { required: true, message: "送货片区港口不能为空", trigger: "blur" }
        ],
        creditLine: [
          { required: true, message: "授信额度不能为空", trigger: "blur" }
        ],
        licenseExpiry: [
          {required: true, message: "执照到期时间不能为空", trigger: "blur"}
        ],
        entrustExpiry: [
          {required: true, message: "委托到期时间不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询销售客户列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeLicenseExpiry && '' != this.daterangeLicenseExpiry) {
        this.queryParams.params["beginLicenseExpiry"] = this.daterangeLicenseExpiry[0];
        this.queryParams.params["endLicenseExpiry"] = this.daterangeLicenseExpiry[1];
      }
      if (null != this.daterangeEntrustExpiry && '' != this.daterangeEntrustExpiry) {
        this.queryParams.params["beginEntrustExpiry"] = this.daterangeEntrustExpiry[0];
        this.queryParams.params["endEntrustExpiry"] = this.daterangeEntrustExpiry[1];
      }
      listCustomer(this.queryParams).then(response => {
        this.customerList = response.rows;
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
        name: null,
        taxId: null,
        creditId: null,
        registerAddress: null,
        registerCapital: null,
        collectionName: null,
        collectionAccount: null,
        bankName: null,
        principal: null,
        businessContract: null,
        businessContractTel: null,
        businessPrincipal: null,
        businessPrincipalTel: null,
        statementContract: null,
        statementTel: null,
        email: null,
        fax: null,
        invoiceName: null,
        invoiceTaxId: null,
        invoiceAddress: null,
        invoiceTel: null,
        accountPeriod: null,
        shipAddress: null,
        shipPortId: null,
        creditLine: null,
        licenseExpiry: null,
        entrustExpiry: null,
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
      this.daterangeLicenseExpiry = [];
      this.daterangeEntrustExpiry = [];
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
      this.title = "添加销售客户";
    },
    /** 打开拜访记录 */
    handleVisited(row) {
      this.visitRecord.title = row.name + '拜访记录';
      this.visitRecord.customerId = row.id;
      this.visitRecord.open = true;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCustomer(id).then(response => {
        this.form = response.data;
        this.form.imgUrlList = this.form.imgList.map(v => v.url).join(',');
        this.form.fileUrlList = this.form.fileList.map(v => v.url).join(',');
        this.open = true;
        this.title = "修改销售客户";
      });
    },
    displayFinanceUnitInfo(row) {
      this.reset();
      const id = row.id || this.ids
      getCustomer(id).then(response => {
        this.form = response.data;
        this.form.imgUrlList = this.form.imgList.map(v => v.url).join(',');
        this.form.fileUrlList = this.form.fileList.map(v => v.url).join(',');
        this.display.open = true;
        this.display.title = '销售客户信息';
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          console.log('imgList', this.form.imgUrlList);
          console.log('fileList', this.form.fileUrlList);
          if(this.form.imgUrlList !== undefined &&this.form.imgUrlList !== null && this.form.imgUrlList !== '') {
            let imgUrlList = this.form.imgUrlList.split(',')
            if (imgUrlList === null) {
              imgUrlList = [];
            }
            this.form.imgList = [];
            imgUrlList.forEach(imgUrl => {
              let uploadFileName = imgUrl.replace(/(.*\/)*([^.]+).*/ig, "$2");
              let imgType = imgUrl.replace(/.+\./, "");
              let split = uploadFileName.split('_');
              let imgName = split.slice(0, split.length - 1).join('_')
              console.log('imageName', imgName)
              console.log('imgType', imgType)
              this.form.imgList.push({
                name: imgName,
                type: imgType,
                url: imgUrl
              })
            })
          }
          if(this.form.fileUrlList !== undefined && this.form.fileUrlList !== null && this.form.fileUrlList !== '') {
            let fileUrlList = this.form.fileUrlList.split(',');
            if (fileUrlList === null) {
              fileUrlList = [];
            }
            this.form.fileList = [];
            fileUrlList.forEach(fileUrl => {
              let uploadFileName = fileUrl.replace(/(.*\/)*([^.]+).*/ig, "$2");
              let fileType = fileUrl.replace(/.+\./, "");
              let split = uploadFileName.split('_');
              let fileName = split.slice(0, split.length - 1).join('_')
              this.form.fileList.push({
                name: fileName,
                type: fileType,
                url: fileUrl
              })
            })
          }
          if (this.form.id != null) {
            updateCustomer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCustomer(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售客户编号为"' + ids + '"的数据项？').then(function () {
        return delCustomer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('sell/customer/export', {
        ...this.queryParams
      }, `customer_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
