// SocialMedia
// __________________________
// - posts : ArrayList<String>
// _______________________________________
// + SocialMedia(filename : String) 1pts
// + postsWithLength(minLength : int) : int 2pt
// + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
// + main(args : String[]) : void 5pts

import java.util.ArrayList;

public class SocialMedia {

    private ArrayList<String> posts;

    public SocialMedia(String filename){
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength){
        int count = 0;
        // for(int i = 0; i <posts.size(); i++){
        //     String post = posts.get(i);
        //     if(post.length()>= minLength){
        //         count++;
        //     }
        // }

        for (String p : posts){
            if(p.length()>= minLength){
                count++;
            }
        }

        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag){
        ArrayList<String> list = new ArrayList<String>();
        for(String p: posts){
            if(p.indexOf(hashtag)!= -1){
                list.add(p);
            }
        }
        return list;
    }


    public static void main(String[] args){
        // Test with sample1.txt 
        SocialMedia s1 = new SocialMedia("sample1.txt");
        System.out.println("Posts >= 50 chars: " + s1.postsWithLength(50));
        System.out.println("Posts >= 70 chars: " + s1.postsWithLength(70));
        System.out.println("Posts with #Java: " + s1.postsWithHashtag("#Java"));

        // Test with sample2.txt
        SocialMedia s2 = new SocialMedia("sample2.txt");
        System.out.println("Posts >= 80 chars: " + s2.postsWithLength(80));
        System.out.println("Posts with #Marvel: " + s2.postsWithHashtag("#Marvel"));
        System.out.println("Posts with #EndgameHype: " + s2.postsWithHashtag("#EndgameHype"));
    }
    }

