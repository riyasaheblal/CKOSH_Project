package com.kyc.BankRepository;

import java.util.List;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Repository
public class CkycDataRepository {

	@PersistenceContext
	private EntityManager entityManager;

	@SuppressWarnings("unchecked")
	public List<Object[]> fetchCkycData(int start, int length) {
		// Define the native SQL query with placeholders for offset and limit
		String sql = """
				SELECT
				    c.id,
				    c.branch_id,
				    c.customer_id,
				    c.fullname->>'$.prefix' AS prefix,
				    c.fullname->>'$.firstName' AS firstName,
				    c.fullname->>'$.middleName' AS middleName,
				    c.fullname->>'$.lastName' AS lastName,
				    c.ckyc_datacol1,
				    c.errordetails
				FROM
				    ckyc_data c
				WHERE
				    status = 6 
				LIMIT :start, :length
				""";

		// Create the query and set the dynamic offset and limit parameters
		Query nativeQuery = entityManager.createNativeQuery(sql);
		nativeQuery.setParameter("start", start);
		nativeQuery.setParameter("length", length);

		return nativeQuery.getResultList();
	}
	
	public List<Object[]> getLeLapsed(int start, int length)
	{
		String sql = """
				SELECT
				    c.id,
				    c.branch_id,
				    c.customer_id,
				    c.fullname->>'$.prefix' AS prefix,
				    c.fullname->>'$.firstName' AS firstName,
				    c.fullname->>'$.middleName' AS middleName,
				    c.fullname->>'$.lastName' AS lastName,
				    c.ckyc_datacol1,
				    c.errordetails
				FROM
				    ckyc_data_relatedcustomer c
				WHERE
				    status = 6 
				LIMIT :start, :length
				""";

		// Create the query and set the dynamic offset and limit parameters
		Query nativeQuery = entityManager.createNativeQuery(sql);
		nativeQuery.setParameter("start", start);
		nativeQuery.setParameter("length", length);

		return nativeQuery.getResultList();
	}

	@SuppressWarnings("unchecked")
	public int fetchLapsedCount() {
		// Define the native SQL query to count rows
		String sql = """
				SELECT
				    COUNT(customer_id)
				FROM
				    ckyc_data c
				WHERE
				    c.status = 6 
				""";

		// Create the query
		Query nativeQuery = entityManager.createNativeQuery(sql);

		// Fetch and return the count as an integer
		Number result = (Number) nativeQuery.getSingleResult();
		return result != null ? result.intValue() : 0;
	}

	@SuppressWarnings("unchecked")
	public boolean existsByCustomerIdAndRecordTypeAndStatusIn(String customerId, String rowId) {
		// Define the native SQL query to count rows
		String sql = """
				SELECT
				    COUNT(*)
				FROM
				    ckyc_data c
				WHERE
				    c.status = 6
				    AND c.customer_id = :customerId
                    AND c.id = :rowId
				""";

		// Create the query
		Query nativeQuery = entityManager.createNativeQuery(sql);
		nativeQuery.setParameter("customerId", customerId);
		nativeQuery.setParameter("rowId", rowId);

		// Fetch the result as a single count
		Number result = (Number) nativeQuery.getSingleResult();

		// Return true if the count is greater than 0, indicating existence of the
		// record
		return result != null && result.intValue() > 0;
	}

	@SuppressWarnings("unchecked")
	public List<Object[]> fetchCkycDataByCustomerId(String customerId) {
		// Define the native SQL query with customerId as a parameter
		String sql = """
				SELECT
				    c.id,
				    c.branch_id,
				    c.customer_id,
				    c.fullname->>'$.prefix' AS prefix,
				    c.fullname->>'$.firstName' AS firstName,
				    c.fullname->>'$.middleName' AS middleName,
				    c.fullname->>'$.lastName' AS lastName,
				    c.ckyc_datacol1,
				    c.errordetails
				FROM
				    ckyc_data c
				WHERE
				   c.customer_id = :customerId AND c.status = 6
				""";

		// Create the query and set the dynamic customer_id parameter
		Query nativeQuery = entityManager.createNativeQuery(sql);
		nativeQuery.setParameter("customerId", customerId);

		// Assuming you want to return a single result, use getSingleResult if expecting
		// one record
		return nativeQuery.getResultList(); // Returns a single row of data
	}

	@SuppressWarnings("unchecked")
	public List<Object[]> fetchReportData() {
		// Define the native SQL query with placeholders for offset and limit
		String sql = """
				SELECT
				    c.id,
				    c.branch_id,
				    c.customer_id,
				    c.fullname->>'$.prefix' AS prefix,
				    c.fullname->>'$.firstName' AS firstName,
				    c.fullname->>'$.middleName' AS middleName,
				    c.fullname->>'$.lastName' AS lastName,
				    c.ckyc_datacol1,
				    c.errordetails
				FROM
				    ckyc_data c
				WHERE
				    c.status = 6
				""";

		// Create the query and set the dynamic offset and limit parameters
		Query nativeQuery = entityManager.createNativeQuery(sql);
//        nativeQuery.setParameter("start", start);
//        nativeQuery.setParameter("length", length);

		return nativeQuery.getResultList();
	}

}
