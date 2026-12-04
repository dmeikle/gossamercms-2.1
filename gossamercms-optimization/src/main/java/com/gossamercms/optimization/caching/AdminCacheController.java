package com.gossamercms.optimization.caching;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Clears the in-process response cache. SQL scripts and other changes made
 * outside the HTTP filter never trigger the usual eviction rules.
 */
@RestController
@RequestMapping("/admin/cache")
public class AdminCacheController {

    private final ObjectProvider<ApplicationResponseCache> cache;

    public AdminCacheController(ObjectProvider<ApplicationResponseCache> cache) {
        this.cache = cache;
    }

    @PostMapping
    public Map<String, Object> clear() {
        ApplicationResponseCache store = cache.getIfAvailable();
        long entries = store == null ? 0 : store.clear();
        return Map.of("cleared", true, "entries", entries);
    }
}
