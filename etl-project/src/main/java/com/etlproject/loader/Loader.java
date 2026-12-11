package com.etlproject.loader;

import java.util.List;
import java.util.Map;

public interface Loader {

    void load(
            List<Map<String, Object>> data
    );

}