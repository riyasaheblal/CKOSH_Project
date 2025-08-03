package com.kyc.model;

import java.util.List;

public class DataTableCustomersLegal {
	 private List<LegalCustomer> customers;
	    private int recordsFilteredCount;
	    private int recordsCount;
		public List<LegalCustomer> getCustomers() {
			return customers;
		}
		public void setCustomers(List<LegalCustomer> customers) {
			this.customers = customers;
		}
		public int getRecordsFilteredCount() {
			return recordsFilteredCount;
		}
		public void setRecordsFilteredCount(int recordsFilteredCount) {
			this.recordsFilteredCount = recordsFilteredCount;
		}
		public int getRecordsCount() {
			return recordsCount;
		}
		public void setRecordsCount(int recordsCount) {
			this.recordsCount = recordsCount;
		}
	    
	    
	    
	     
}
