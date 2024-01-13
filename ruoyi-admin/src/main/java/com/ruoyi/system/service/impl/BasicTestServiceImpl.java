package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BasicTestMapper;
import com.ruoyi.system.domain.BasicTest;
import com.ruoyi.system.service.IBasicTestService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StreamUtils;

import javax.annotation.Resource;

/**
 * 测试Service业务层处理
 * 
 * @author hongru
 * @date 2024-01-13
 */
@Service
public class BasicTestServiceImpl implements IBasicTestService {
    @Resource
    private BasicTestMapper basicTestMapper;

    /**
     * 查询测试
     * 
     * @param testId 测试主键
     * @return 测试
     */
    @Override
    public BasicTest selectBasicTestByTestId(Long testId) {
        return basicTestMapper.selectBasicTestByTestId(testId);
    }

    /**
     * 查询测试列表
     * 
     * @param basicTest 测试
     * @return 测试
     */
    @Override
    public List<BasicTest> selectBasicTestList(BasicTest basicTest) {
        return basicTestMapper.selectBasicTestList(basicTest);
    }

    @Transactional
    @Override
    public int insertBasicTestBatch(List<BasicTest> basicTestList) {
        return StreamUtil.of(basicTestList)
                .mapToInt(this::insertBasicTest)
                .sum();
    }

    /**
     * 新增测试
     * 
     * @param basicTest 测试
     * @return 结果
     */
    @Override
    public int insertBasicTest(BasicTest basicTest) {
        return basicTestMapper.insertBasicTest(basicTest);
    }

    /**
     * 修改测试
     * 
     * @param basicTest 测试
     * @return 结果
     */
    @Override
    public int updateBasicTest(BasicTest basicTest) {
        return basicTestMapper.updateBasicTest(basicTest);
    }

    @Transactional
    @Override
    public int updateBasicTestBatch(List<BasicTest> basicTestList) {
        return StreamUtil.of(basicTestList)
                .mapToInt(this::updateBasicTest)
                .sum();
    }

    /**
     * 批量删除测试
     * 
     * @param testIds 需要删除的测试主键
     * @return 结果
     */
    @Override
    public int deleteBasicTestByTestIds(Long[] testIds) {
        return basicTestMapper.deleteBasicTestByTestIds(testIds);
    }

    /**
     * 删除测试信息
     * 
     * @param testId 测试主键
     * @return 结果
     */
    @Override
    public int deleteBasicTestByTestId(Long testId) {
        return basicTestMapper.deleteBasicTestByTestId(testId);
    }
}
