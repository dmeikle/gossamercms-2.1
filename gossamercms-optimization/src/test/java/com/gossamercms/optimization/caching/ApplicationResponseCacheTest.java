package com.gossamercms.optimization.caching;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApplicationResponseCacheTest {

    @Test
    void clearDropsEveryStoredResponse() {
        ApplicationResponseCache cache = new ApplicationResponseCache(
                Caffeine.newBuilder().maximumSize(10).build()
        );
        cache.store("a", new CachedHttpResponse(200, "application/json", new byte[] {1}, null, -1, 1_000));
        cache.store("b", new CachedHttpResponse(200, "application/json", new byte[] {2}, null, -1, 1_000));

        long removed = cache.clear();

        assertEquals(2, removed);
        assertTrue(cache.find("a").isEmpty());
        assertTrue(cache.find("b").isEmpty());
    }
}
