package com.example.lab2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * LAB 2: 컴포넌트와 Props (React 비교용 데모 컨트롤러)
 * ====================================================
 *
 * 📌 React LAB 2와의 비교 포인트:
 *
 *   React:     <UserCard name="김철수" email="kim@test.com" />
 *   Thymeleaf: model.addAttribute("name", "김철수") → th:text="${name}"
 *
 *   React:     props로 컴포넌트에 데이터 전달
 *   Thymeleaf: Controller → Model → View (th:text, th:each, th:if)
 *
 * ====================================================
 * 데이터 흐름 비교:
 *
 *   [Thymeleaf]
 *   Controller  ──addAttribute──▶  Model  ──th:text──▶  View(HTML)
 *
 *   [React]
 *   부모 컴포넌트  ──props──▶  자식 컴포넌트  ──{props.name}──▶  JSX
 *
 * ====================================================
 */
@Controller
@RequestMapping("/demo")
public class Lab2DemoController {

    // =========================================================
    // 메인 홈 페이지
    // 각 Step으로 이동하는 네비게이션
    // =========================================================
    @GetMapping
    public String home() {
        return "demo/home";
    }

    // =========================================================
    // STEP 1: 기본 Props 전달
    // =========================================================
    //
    // React에서 Props란?
    //   → 부모 → 자식 컴포넌트로 데이터를 넘기는 매개변수
    //   → <UserCard name="김철수" email="kim@test.com" />
    //
    // Thymeleaf에서 같은 개념:
    //   → Controller가 Model에 데이터를 담음
    //   → View(HTML)에서 th:text="${변수명}"으로 사용
    //
    // 핵심 비교:
    //   React  : const UserCard = ({ name, email, role }) => ...
    //   Thyme  : model.addAttribute("name", "김철수");
    //            <h3 th:text="${name}">이름</h3>
    // =========================================================
    @GetMapping("/step1")
    public String step1(Model model) {

        // 📌 React 비교: <UserCard name="김철수" />
        // React에서는 JSX 속성으로 전달, Thymeleaf에서는 Model에 담음
        model.addAttribute("name", "김철수");

        // 📌 React 비교: <UserCard email="kim@test.com" />
        model.addAttribute("email", "kim@test.com");

        // 📌 React 비교: <UserCard role="Frontend Developer" />
        model.addAttribute("role", "Frontend Developer");

        // demo/step1.html 렌더링
        return "demo/step1";
    }

    // =========================================================
    // STEP 2: 리스트 + 조건부 렌더링
    // =========================================================
    //
    // React에서 리스트 렌더링:
    //   → users.map(user => <UserCard key={user.id} {...user} />)
    //
    // Thymeleaf에서 리스트 렌더링:
    //   → <div th:each="user : ${users}">
    //       <h3 th:text="${user.name}">이름</h3>
    //     </div>
    //
    // React에서 조건부 렌더링:
    //   → {user.active && <span>활성</span>}
    //   → {user.active ? <Badge>활성</Badge> : <Badge>비활성</Badge>}
    //
    // Thymeleaf에서 조건부 렌더링:
    //   → <span th:if="${user.active}">활성</span>
    //   → <span th:unless="${user.active}">비활성</span>
    //
    // 📌 Map 데이터 접근:
    //   Map.of("name","김철수") → ${user.name} → user.get("name")
    //   Thymeleaf은 자동으로 Map의 get() 메서드를 호출함
    // =========================================================
    @GetMapping("/step2")
    public String step2(Model model) {

        // 📌 React 비교:
        // const users = [
        //   { id: 1, name: "김철수", email: "kim@test.com", active: true },
        //   { id: 2, name: "이영희", email: "lee@test.com", active: false },
        //   { id: 3, name: "박민준", email: "park@test.com", active: true },
        // ];
        List<Map<String, Object>> users = new ArrayList<>();
        users.add(Map.of("id", 1, "name", "김철수", "email", "kim@test.com", "active", true));
        users.add(Map.of("id", 2, "name", "이영희", "email", "lee@test.com", "active", false));
        users.add(Map.of("id", 3, "name", "박민준", "email", "park@test.com", "active", true));

        // 📌 React 비교: <UserList users={users} />
        model.addAttribute("users", users);

        return "demo/step2";
    }

    // =========================================================
    // STEP 3: Fragment 재사용 (Children Props 비교)
    // =========================================================
    //
    // React에서 컴포넌트 재사용:
    //   → <UserCard user={user} />를 여러 곳에서 import해서 사용
    //   → 같은 컴포넌트에 다른 데이터(props)를 전달
    //
    // Thymeleaf에서 Fragment 재사용:
    //   → th:fragment="card(user)"로 재사용 가능한 HTML 조각 정의
    //   → th:replace="~{파일경로 :: card(${user})}"로 호출
    //
    // ⚠️ 주의: th:each와 th:replace를 같은 태그에 쓰면 안 됨!
    //   → th:replace(우선순위 100)이 th:each(우선순위 200)보다 먼저 실행
    //   → th:replace 실행 시점에 each 변수가 아직 없어서 null 에러 발생
    //
    // 올바른 패턴:
    //   <th:block th:each="user : ${activeUsers}">
    //       <div th:replace="~{fragments/usercard :: card(${user})}"></div>
    //   </th:block>
    //
    // 핵심 비교:
    //   React  : import UserCard from './UserCard';
    //            <UserCard user={user} />
    //   Thyme  : th:fragment="card(user)"         ← 정의 (export)
    //            th:replace="~{파일 :: card(...)}" ← 사용 (import)
    // =========================================================
    @GetMapping("/step3")
    public String step3(Model model) {

        // 📌 React 비교:
        // const activeUsers = users.filter(u => u.active);
        // const inactiveUsers = users.filter(u => !u.active);
        List<Map<String, Object>> activeUsers = List.of(
                Map.of("name", "김철수", "email", "kim@test.com", "role", "Frontend", "active", true),
                Map.of("name", "박민준", "email", "park@test.com", "role", "Full Stack", "active", true)
        );

        List<Map<String, Object>> inactiveUsers = List.of(
                Map.of("name", "이영희", "email", "lee@test.com", "role", "Backend", "active", false)
        );

        // 📌 React 비교:
        // <section>
        //   <h2>활성 사용자</h2>
        //   {activeUsers.map(u => <UserCard key={u.name} user={u} />)}
        // </section>
        model.addAttribute("activeUsers", activeUsers);
        model.addAttribute("inactiveUsers", inactiveUsers);

        return "demo/step3";
    }
}
