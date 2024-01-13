package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BasicTest;

/**
 * 测试Service接口
 * 
 * @author hongru
 * @date 2024-01-13
 */
public interface IBasicTestService {
    /**
     * 查询测试
     * 
     * @param testId 测试主键
     * @return 测试
     */
    BasicTest selectBasicTestByTestId(Long testId);

    /**
     * 查询测试列表
     * 
     * @param basicTest 测试
     * @return 测试集合
     */
    List<BasicTest> selectBasicTestList(BasicTest basicTest);

    /**
     * 新增测试
     * 
     * @param basicTest 测试
     * @return 结果
     */
    int insertBasicTest(BasicTest basicTest);

    /**
     * 批量新增测试
     *
     * @param basicTestList 测试集合
     * @return 结果
     */
    int insertBasicTestBatch(List<BasicTest> basicTestList);

    /**
     * 修改测试
     * 
     * @param basicTest 测试
     * @return 结果
     */
    int updateBasicTest(BasicTest basicTest);

    /**
     * 批量修改测试
     * 
     * @param basicTestList 测试集合
     * @return 结果
     */
    int updateBasicTestBatch(List<BasicTest> basicTestList);

    /**
     * 批量删除测试
     * 
     * @param testIds 需要删除的测试主键集合
     * @return 结果
     */
    int deleteBasicTestByTestIds(Long[] testIds);

    /**
     * 删除测试信息
     * 
     * @param testId 测试主键
     * @return 结果
     */
    int deleteBasicTestByTestId(Long testId);
}
