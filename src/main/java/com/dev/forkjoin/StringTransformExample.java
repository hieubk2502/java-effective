package com.dev.forkjoin;

import com.dev.util.CommonUtil;
import com.dev.util.DataSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

import static com.dev.util.CommonUtil.*;
import static com.dev.util.LoggerUtil.log;

public class StringTransformExample {


    private static final Logger log = LoggerFactory.getLogger(StringTransformExample.class);

    public static void main(String[] args) {
        stopWatch.start();

        List<String> result = new ArrayList<>();
        List<String> nameInput = DataSet.namesList();

        nameInput.forEach(name -> {
            String nameValue = addNameLengthTransform(name);
            result.add(nameValue);
        });

        stopWatch.stop();
        log("Final result: " + result);
        log("Total calculate time: " + stopWatch.getTime());

    }


    private static String addNameLengthTransform(String name) {
        delay(500);
        return name.length() +"-" + name;
    }
}
