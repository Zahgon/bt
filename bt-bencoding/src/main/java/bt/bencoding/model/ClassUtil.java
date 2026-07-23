/*
 * Copyright (c) 2016—2021 Andrei Tomashpolskiy and individual contributors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package bt.bencoding.model;

import java.util.List;
import java.util.Map;

/**
 * Provides utility functions for unchecked conversions.
 *
 * @since 1.0
 */
public class ClassUtil {

    @SuppressWarnings("rawtypes")
    public static <T> T read(Map map, Class<T> type, Object key) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static <T> T readNotNull(Map map, Class<T> type, Object key) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <T> T cast(Class<T> type, Object key, Object value) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> castList(Class<T> elementType, List<?> list) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
