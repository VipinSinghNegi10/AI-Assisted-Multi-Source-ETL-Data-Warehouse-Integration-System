package com.etlproject.extractor;

import java.util.List;
import java.util.Map;

public interface Extractor {

    List<Map<String, Object>> extract();

}