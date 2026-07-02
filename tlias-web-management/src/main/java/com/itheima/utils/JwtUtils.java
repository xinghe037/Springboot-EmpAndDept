package com.itheima.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


//令牌的生成与解析 工具类JwtUtils
public class JwtUtils {

    //秘钥：将“itheima”进行Base64编码 ->“aXRoZWltYQ==”
    private static final String SECRET_KEY = "aXRoZWltYQ=="; //秘钥SECRET_KEY
    private static final long EXPIRATION_TIME = 12 * 60 * 60 * 1000; //令牌有效期为12小时（12 * 60 * 60 * 1000毫秒）



    //生成JWT令牌 generateToken（）- Jwts.builder()
    public static String generateToken(Map<String, Object> claims) {

        //调用 Jwts工具类 的 builder()方法 来构建JWT令牌
        return Jwts.builder()

                //signWith(alg签名算法，秘钥)
                //签名算法 使用：SignatureAlgorithm.HS256
                .signWith(SignatureAlgorithm.HS256,SECRET_KEY)//指定 加密算法 和 秘钥

                //addClaims()方法 添加自定义信息claims，形参传入claims
                .addClaims(claims)

                //setExpiration（）方法，指定令牌的有效时间
                //currentTimeMillis()当前时间开始，往后12小时（12 * 60 * 60 * 1000毫秒）
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))

                //compact()方法生成令牌
                .compact();
    }

    //解析JWT令牌 - Jwts.parser()
    public static Claims parseToken(String token) throws Exception{
        //调用 Jwts工具类 的 parser()方法 来解析JWT令牌
        return Jwts.parser()

                //setSigningKey() 中输入的秘钥 要和上面 生成令牌 时一样
                .setSigningKey(SECRET_KEY)//输入秘钥 SECRET_KEY

                .parseClaimsJws(token)//parseClaimsJws()解析令牌token，形参传入token

                .getBody();//获取到令牌中第二部分的 claims自定义信息
        //只要令牌能成功解析出来，那就是合法的
    }
}
