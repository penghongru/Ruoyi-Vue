package com.ruoyi.app.service;

import com.ruoyi.business.domain.Entry;

import java.util.Map;

public interface IIndexService {
    Map<String,Object> info(Long userId);

    int saveEntry(Entry entry);
}
