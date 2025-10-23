package com.mmall.service;

import com.mmall.beans.CacheKeyConstants;

/**
 * @Author j
 * @Date 2021/7/6 23:05
 * @Version 1.0
 */
public interface SysCacheService {
    void saveCache(String toSavedValue, int timeoutService, CacheKeyConstants prefix);

    void saveCache(String toSavedValue, int timeoutService, CacheKeyConstants prefix,String... keys);

    String getFromCache(CacheKeyConstants prefix, String...keys);

    String generateCacheKey(CacheKeyConstants prefix,String... keys);
}
