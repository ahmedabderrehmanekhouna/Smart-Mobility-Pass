package sn.smp.mobilitypassservice.dto;

import sn.smp.mobilitypassservice.entity.PassType;

public record PassRequest(Long userId, PassType passType, Integer validity) {}
