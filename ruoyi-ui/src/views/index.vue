<template>
  <div class="app-container home" v-hasRole="['admin']">
    <el-row :gutter="20">
      <el-col :span="24">
        <el-row :gutter="20">
          <el-col :span="3">
            <el-card>
              <div slot="header" class="clearfix">
                <span>历史总收入</span>
              </div>
              <div style="font-size: 22px">
                {{info.totalReceive}}
              </div>
            </el-card>
          </el-col>
          <el-col :span="3">
            <el-card>
              <div slot="header" class="clearfix">
                <span>今日收入</span>
              </div>
              <div style="font-size: 22px">
                {{info.todayReceive}}
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-col>
      <el-col :span="12">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-divider>业务员统计</el-divider>
          </el-col>
          <el-col :span="12" v-for="(data,index) in info.businessData" :key="index">
            <el-card>
              <div slot="header" class="clearfix">
                <span>{{data.username}}</span>
                <span style="float: right; padding: 3px 0" type="text">业务量: {{ data.noteList.length }}</span>
              </div>
              <el-table :data="data.noteList">
                <el-table-column label="投票" align="center" prop="title"/>
                <el-table-column align="center" label="结束时间" prop="endDate" width="180">
                  <template v-slot="scope">
                    <div >
                      <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="总收入" align="center" prop="diamondCount"/>
              </el-table>
            </el-card>
          </el-col>
        </el-row>
      </el-col>
      <el-col :span="12">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-divider>录单员统计</el-divider>
            <el-col :span="12" v-for="(data,index) in info.recordData" :key="index">
              <el-card>
                <div slot="header" class="clearfix">
                  <span>{{data.username}}</span>
                  <span style="float: right; padding: 3px 0" type="text">业务量: {{ data.noteList.length }}</span>
                </div>
                <el-table :data="data.noteList">
                  <el-table-column label="投票" align="center" prop="title"/>
                  <el-table-column align="center" label="结束时间" prop="endDate" width="180">
                    <template v-slot="scope">
                      <div >
                        <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
                      </div>
                    </template>
                  </el-table-column>
                </el-table>
              </el-card>
            </el-col>
          </el-col>
        </el-row>
      </el-col>


    </el-row>
  </div>
</template>

<script>
import {indexInfo} from "@/api";

export default {
  name: "Index",
  data() {
    return {
      info: {
        totalReceive: 0,
        todayReceive: 0,
        businessData: [],
        recordData: [],
      }
    };
  },
  created() {
    this.getIndexInfo();
  },
  methods: {
    getIndexInfo() {
      indexInfo().then(res => {
        this.info = res;
      })
    }
  }
};
</script>

<style scoped lang="scss">
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }
  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }
  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: "open sans", "Helvetica Neue", Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }
}
</style>

