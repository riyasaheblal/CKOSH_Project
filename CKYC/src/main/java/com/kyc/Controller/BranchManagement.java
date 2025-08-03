package com.kyc.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BranchRequest;
import com.kyc.service.BranchManagementService;
import com.kyc.serviceimpl.AdminAccess;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin
@RestController
@RequestMapping("/")
public class BranchManagement {

	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private BranchManagementService brManagementService;
	@Autowired
	private jwtutil jwt;
    @Autowired
    private AdminAccess admin;
	@Operation(description = "Request Required:: branchName,token,cersaiId,branchId")
	@PostMapping("/addBranch")
	public ResponseEntity<?> addBranch(@RequestBody BranchRequest req) {
		String branchId = req.getBranchId();
		String branchName = req.getBranchName();
		String cersaiId = req.getCersaiId();
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {
			response = brManagementService.addbranch(branchId, branchName, cersaiId);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required:: token,branchId,existingBranchId,cersaiId")
	@PostMapping("/updateBranch")
	public ResponseEntity<?> updateBranch(@RequestBody BranchRequest req) {
		String existbranchid = req.getExistingBranchId();
		String branchId = req.getBranchId();
		String cersaiId = req.getCersaiId();
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {
			if (branchId.isEmpty() || existbranchid.isEmpty() || cersaiId.isEmpty() || branchId == null
					|| existbranchid == null || cersaiId == null) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Please fill branchId,existbranchid, cersaiId");
				return ResponseEntity.ok(response);
			}

			response = brManagementService.updatebranch(branchId, cersaiId, existbranchid);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required:: token,branchId")
	@PostMapping("/getDeletedBranch")
	public ResponseEntity<?> deletedBranch(@RequestBody BranchRequest req) {
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {
			response = brManagementService.getdeletedBranches();
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required:: token")
	@PostMapping("/getAllBranchList")
	public ResponseEntity<?> getAllBranchList(@RequestBody BranchRequest req) {
		String branchId = req.getBranchId();

		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {
			String bankCode = jwt.extractBankCode(token);
			System.out.println(bankCode);
			response = brManagementService.getAllbranch();
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required:: token,branchId")
	@PostMapping("/restoreDeletedBranch")
	public ResponseEntity<?> updateDeleteBranch(@RequestBody BranchRequest req) {
		String branchId = req.getBranchId();

		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {
			if (branchId.isEmpty() || branchId == null) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Please fill branchId");
				return ResponseEntity.ok(response);

			}

			response = brManagementService.updateDeletebr(branchId);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required:: token,branchId")
	@PostMapping("/getBranch")
	public ResponseEntity<?> getBranch(@RequestBody BranchRequest req) {
		String branchId = req.getBranchId();

		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {

			if (branchId.isEmpty() || branchId == null) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Please fill branchId");
				return ResponseEntity.ok(response);

			}
			response = brManagementService.getbranch(branchId);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required:: token,branchId")
	@PostMapping("/deleteBranch")
	public ResponseEntity<?> deleteBranch(@RequestBody BranchRequest req) {
		String branchid = req.getBranchId();
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		 boolean adminRole = admin.Adminrole(token);
		    if (!adminRole) {
		        response.setMessage("This is not an admin user");
		        response.setErrorCode(errorcode.ERRORCODE);
		        return ResponseEntity.ok(response);
		    }
		try {
			if (branchid.isEmpty() || branchid == null) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Please fill branchId");
				return ResponseEntity.ok(response);

			}
			response = brManagementService.deleteBranch(branchid);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

}
