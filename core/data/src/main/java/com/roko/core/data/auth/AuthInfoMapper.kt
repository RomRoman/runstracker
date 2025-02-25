package com.roko.core.data.auth

import com.roko.core.domain.AuthInfo

fun AuthInfo.toAuthInfoSerializable() = AuthInfoSerializable(
       accessToken = accessToken,
       refreshToken = refreshToken,
       userId = userId
   )

fun AuthInfoSerializable.toAuthInfoDomain() = AuthInfo(
    accessToken = accessToken,
    refreshToken = refreshToken,
    userId = userId
)
 
 
 