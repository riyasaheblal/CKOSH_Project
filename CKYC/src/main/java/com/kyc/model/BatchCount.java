package com.kyc.model;
import java.util.*;
public class BatchCount {
	 private List<GetBatchesRes> data;
	    private long count;
		public List<GetBatchesRes> getData() {
			return data;
		}
		public void setData(List<GetBatchesRes> data) {
			this.data = data;
		}
		public long getCount() {
			return count;
		}
		public void setCount(long count) {
			this.count = count;
		}
		public BatchCount(List<GetBatchesRes> data, long count) {
			super();
			this.data = data;
			this.count = count;
		}
	
	    
	    
	    

}
