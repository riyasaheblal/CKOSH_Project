package com.kyc.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThemeConfig {

	private ColorCombination colorCombination;
	private DataString dataString;
	private String theme = "L";
	private String token;
	private boolean showDateFlag = false; // use to show or hide large no. of bank customers

	public ThemeConfig() {

	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public ColorCombination getColorCombination() {
		return colorCombination;
	}

	public void setColorCombination(ColorCombination colorCombination) {
		this.colorCombination = colorCombination;
	}

	public DataString getDataString() {
		return dataString;
	}

	public void setDataString(DataString dataString) {
		this.dataString = dataString;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}

	public boolean isShowDateFlag() {
		return showDateFlag;
	}

	public void setShowDateFlag(boolean showDateFlag) {
		this.showDateFlag = showDateFlag;
	}

	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("{");

	    sb.append("\"theme\": \"").append(theme).append("\", ");

	    if (dataString != null) {
	        sb.append("\"dataString\": ").append(dataString.toString()).append(", ");
	    }

	    sb.append("\"showDateFlag\": ").append(showDateFlag ? 1 : 0).append(", ");

	    if (colorCombination != null) {
	        sb.append("\"colorCombination\": ").append(colorCombination.toString());
	    }

	    sb.append("}");
	    return sb.toString();
	}


//    @Override
//    public String toString() {
//        try {
//            return new ObjectMapper().writeValueAsString(this);
//        } catch (Exception e) {
//            return "{}";
//        }
//    }

}
