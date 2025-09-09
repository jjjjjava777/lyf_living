package com.lyf.lyfliving.commodity.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

import com.lyf.common.valid.EnumValidate;
import com.lyf.common.valid.SaveGroup;
import com.lyf.common.valid.UpdateGroup;
import com.lyf.common.valid.UpdateIsShowGroup;
import lombok.Data;
import org.hibernate.validator.constraints.URL;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.*;

/**
 * 家居品牌
 * 
 * @author lyf
 * @email lyf@gmail.com
 * @date 2025-09-14 16:47:50
 */
@Data
@TableName("commodity_brand")
public class BrandEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId
	@NotNull(groups = {UpdateGroup.class,UpdateIsShowGroup.class}, message = "要指定修改id")
	@Null(groups = SaveGroup.class,message = "添加时不能含有id")
	private Long id;
	/**
	 * 品牌名
	 */
	@NotBlank(message = "品牌名不能为空", groups = {SaveGroup.class, UpdateGroup.class})
	private String name;
	/**
	 * logo
	 */
	@NotBlank(message = "logo不能为空", groups = {SaveGroup.class})
	@URL(message = "logo不是个合法的URL", groups = {SaveGroup.class, UpdateGroup.class})
	private String logo;
	/**
	 * 说明
	 */
	@NotBlank(message = "说明不能为空", groups = {SaveGroup.class})
	private String description;
	/**
	 * 显示
	 */
	@NotNull(message = "显示状态不能为空", groups = {SaveGroup.class, UpdateGroup.class, UpdateIsShowGroup.class})
//	@EnumValidate(regexp = "^[01]$", message = "排序必须是0/1", groups = {SaveGroup.class, UpdateGroup.class})
	@EnumValidate(values={1,0}, groups = {SaveGroup.class, UpdateGroup.class, UpdateIsShowGroup.class})
	private Integer isshow;
	/**
	 * 检索首字母
	 */
	@NotNull(message = "检索首字母不能为空", groups = {SaveGroup.class})
	@Pattern(regexp = "^[a-zA-Z]$",message = "检索首字母必须是a-z或A-Z", groups = {SaveGroup.class, UpdateGroup.class})
	private String firstLetter;
	/**
	 * 排序
	 */
	@NotNull(message = "排序不能为空", groups = {SaveGroup.class})
	@Min(value = 0,message = "排序值必须大于等于0", groups = {SaveGroup.class, UpdateGroup.class})
	private Integer sort;

}
