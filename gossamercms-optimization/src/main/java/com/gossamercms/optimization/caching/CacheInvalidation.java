package com.gossamercms.optimization.caching;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * A successful write whose path matches {@code pattern} drops the cache entry for that
 * path, plus any extra {@code evict} patterns.
 */
@Data
public class CacheInvalidation {

    private List<String> methods = new ArrayList<>();

    private String pattern;

    private List<String> evict = new ArrayList<>();
}
