package com.kyc.serviceimpl;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.RecentFixesCount;
import com.kyc.model.RecentFixesRequest;
import com.kyc.model.RecentFixesResponse;
import com.kyc.service.RecentFixes;
@Service
public class RecentFixesServiceImpl implements RecentFixes
{
    @Autowired
    private jwtutil jwt;
    
    @Autowired
    private UserLoginRepo userRepo;

    @Autowired
    private tokenValidator tokenvalidation;

    @Autowired
    private errorcodeutility errorcode;

    @Autowired
    private Ckyc_customerRepository repo;

    @Override
    public ResponseBean get_Recent_Fixes (RecentFixesRequest request)
    {
        ResponseBean response = new ResponseBean();
        if (tokenvalidation.validateToken(request.getToken()))
        {
            String userid = jwt.extractuserId(request.getToken());
            UserMaster user = userRepo.findbyUserName(userid);
            if (request.getStart().equals("") || request.getLength().equals(""))
            {
                response.setMessage("Invalid option selected");
                response.setErrorCode(errorcode.ERRORCODE);
                return response;
            }
            else
            {
                RecentFixesCount recentFixesResponse = getRecentFixes(user, request);
                if (recentFixesResponse == null || recentFixesResponse.getData().isEmpty())
                {
                    response.setMessage("No data available");
                    response.setErrorCode(errorcode.ERRORCODE);
                }
                else
                {
                    response.setMessage("Data is available");
                    response.setResponse(recentFixesResponse);
                }
            }
        }
        else
        {
            response.setMessage(errorcode.reLoginMsg);
            response.setErrorCode(errorcode.unAuthenticated);
        }
        return response;
    }
    public RecentFixesCount getRecentFixes (UserMaster user, RecentFixesRequest request)
    {
        try
        {
            int page = Integer.parseInt(request.getStart());
            int size = Integer.parseInt(request.getLength());
            Pageable pageable = PageRequest.of(page, size);
            List <Object []> Recent_Fixes = repo.getRecentFixes(pageable);
            if (Recent_Fixes == null || Recent_Fixes.isEmpty())
            {
                return null;
            }
            List <RecentFixesResponse> responseList = Recent_Fixes.stream().map(row ->
            {
                    RecentFixesResponse response = new RecentFixesResponse();
                    response.setRowId((Integer) row[0]);
                    response.setDescription((String) row[1]);
                    response.setUserRole((String) row[2]);
                    response.setLiveStatus((String) row[3]);
                    response.setDate((java.util.Date) row[4]);
                    response.setVersion((String) row[5]);
                    return response;
                })
                .collect(Collectors.toList());
            RecentFixesCount recentFixesCount = new RecentFixesCount();
            recentFixesCount.setData(responseList);
            recentFixesCount.setTotalCount(repo.getTotalRecentFixes());
            return recentFixesCount;
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("Invalid pagination inputs", e);
        }
    }
}