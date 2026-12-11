package br.edu.infnet.domain;

import org.json.simple.JSONObject;

public class PostMapper {
    public static JSONObject postToJson(Post post) {
        if(post == null) {
            return null;
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", post.getId());
        jsonObject.put("userId", post.getUserId());
        jsonObject.put("title", post.getTitle());
        jsonObject.put("body", post.getBody());
        return jsonObject;
    }

    public static Post jsonToPost(JSONObject jsonObject) {
        if(jsonObject == null) {
            return null;
        }
        Post post = new Post();
        post.setId((long) jsonObject.get("id"));
        post.setUserId((long) jsonObject.get("userId"));
        post.setTitle((String) jsonObject.get("title"));
        post.setBody((String) jsonObject.get("body"));
        return post;
    }
}
