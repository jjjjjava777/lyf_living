package com.lyf.lyfliving.commodity.controller;


import com.aliyun.oss.*;
import com.lyf.common.utils.R;
import com.lyf.lyfliving.commodity.service.CategoryService;
import com.lyf.lyfliving.commodity.service.impl.CategoryServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

@RestController
@Slf4j
public class TestController {
    @RequestMapping("/test")
    public R testUpload() throws FileNotFoundException {
        // Endpoint以华东1（杭州）为例，其它Region请按实际情况填写。
        String endpoint = "oss-cn-chengdu.aliyuncs.com";

        String accessKeyId = "LTAI5t7EZ5pD5WgoPkdHURtr";
        String accessKeySecret = "1RqQDujhi4cn7paHG3VCLPmtomk4cS";
        // 填写Bucket名称，例如examplebucket。
        String bucketName = "lyf10000";
        // 填写Object完整路径，完整路径中不能包含Bucket名称，例如exampledir/exampleobject.txt。
        // 文件上传后的文件名
        String objectName = "example.png";
        // 填写本地文件的完整路径，例如D:\\localpath\\examplefile.txt。
        // 如果未指定本地路径，则默认从示例程序所属项目对应本地路径中上传文件流。
        // 这里指定你要上传的文件完整的路径
        String filePath = "D:\\example.png";

        // 创建OSSClient实例。
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);

        try {
            InputStream inputStream = new FileInputStream(filePath);
            // 创建PutObject请求。
            ossClient.putObject(bucketName, objectName, inputStream);
        } catch (OSSException oe) {
            System.out.println("Caught an OSSException, which means your request made it to OSS, "
                    + "but was rejected with an error response for some reason.");
            System.out.println("Error Message:" + oe.getErrorMessage());
            System.out.println("Error Code:" + oe.getErrorCode());
            System.out.println("Request ID:" + oe.getRequestId());
            System.out.println("Host ID:" + oe.getHostId());
        } catch (ClientException ce) {
            System.out.println("Caught an ClientException, which means the client encountered "
                    + "a serious internal problem while trying to communicate with OSS, "
                    + "such as not being able to access the network.");
            System.out.println("Error Message:" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
        return R.ok();
    }

    @Resource
    private OSSClient ossClient;

    @RequestMapping("/test2")
    public R testUpload2() throws FileNotFoundException {
        ossClient.putObject("lyf10000", "example2.png", new FileInputStream("D:\\example2.png"));
        ossClient.shutdown();
        return R.ok();
    }
    @Resource
    CategoryService categoryService;
    @RequestMapping("/test3")
    public R getCascadedCategoryId(Long categoryId) throws FileNotFoundException {
        Long[] cascadedCategoryId = categoryService.getCascadedCategoryId(categoryId);
        return R.ok().put("cascadedCategoryId", cascadedCategoryId);
    }
}
