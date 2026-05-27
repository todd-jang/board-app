package com.board;

import com.board.entity.Post;
import com.board.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PostRepository postRepository;

    public DataInitializer(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Override
    @SuppressWarnings("null")
    public void run(String... args) {
        if (postRepository.count() == 0) {
            Post post1 = Post.builder()
                .title("Welcome to the Premium Board!")
                .content("This is our first post on this brand new platform.")
                .author("Admin")
                .category("notice")
                .build();
            postRepository.save(post1);
            
            Post post2 = Post.builder()
                .title("How to use the glassmorphism UI")
                .content("Just look at how beautiful it is!")
                .author("DesignTeam")
                .category("tip")
                .build();
            postRepository.save(post2);

            Post post3 = Post.builder()
                .title("CAD(AutoCAD) LISP 및 MaxScript를 활용한 3층 건축 시나리오 자동화")
                .content("CAD(AutoCAD)용 LISP는 주로 '평면 설계의 자동화와 규격화'에, MaxScript는 '3D 대량 배치와 시각화 제어'에 특화되어 있습니다. 요청하신 3층 목조 및 벽돌 건축 시나리오에 맞춰 설명과 예시 코드를 드릴게요.<br><br><b>1. AutoCAD LISP: 구조 설계 및 부재 배치 자동화</b><br>LISP는 설계 규정(IBC 등)에 따른 반복적인 선 작업을 자동화하는 데 탁월합니다.<br><br><b>2. MaxScript: 3D 객체 생성 및 자재 제어</b><br>MaxScript는 CAD에서 가져온 선 데이터를 기반으로 실제 '입체감과 재질'을 부여하는 데 사용합니다.<br><br><b>3. 두 스크립트의 협업 프로세스</b><br>LISP (1단계): 설계 규정에 맞춰 평면 라인과 스터드 위치를 정확한 수치로 뽑아냅니다.<br>MaxScript (2단계): CAD 라인을 읽어와서 벽체 두께를 주고, 재질을 입히며, 북미 현대식 가구를 배치합니다.")
                .author("Architect")
                .category("showcase")
                .build();
            postRepository.save(post3);
        }
    }
}
