package com.hng.internship.profile_intelligence.response;

import com.hng.internship.profile_intelligence.model.Data;
import com.hng.internship.profile_intelligence.model.Profile;

import java.util.List;

public record ProfileResponse(String status, int page, int limit, long total, List<Data> data) {
}
