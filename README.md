# Backend · 테커 2027 겨울 부트캠프

API, 서비스 로직, 데이터 처리를 담당합니다. 현재는 주제를 논의하며 협업 환경을 준비하는 단계입니다.

[팀 소개](https://github.com/Techeer-Bootcamp-2027-winter-Team) · [Frontend](https://github.com/Techeer-Bootcamp-2027-winter-Team/frontend) · [작업 보드](https://github.com/orgs/Techeer-Bootcamp-2027-winter-Team/projects/1/views/1) · [일정표](https://github.com/orgs/Techeer-Bootcamp-2027-winter-Team/projects/1/views/2)

## 작업 시작하기

```sh
git clone https://github.com/Techeer-Bootcamp-2027-winter-Team/backend.git
cd backend
git config --local commit.template .github/commit_template.txt
```

마지막 명령은 이 저장소에서 `git commit`을 실행할 때 [커밋 양식](.github/commit_template.txt)을 엽니다.

## 이슈와 PR

- [작업 요청](https://github.com/Techeer-Bootcamp-2027-winter-Team/backend/issues/new?template=task.yml)에 변경 이유와 완료 조건을 적습니다. 완료 조건은 한 줄에 하나씩 작성합니다.
- [버그 신고](https://github.com/Techeer-Bootcamp-2027-winter-Team/backend/issues/new?template=bug.yml)에는 요청 경로와 재현에 필요한 입력값, 실제 결과와 기대한 결과를 적습니다.
- 이슈의 **Projects**에서 **테커 2027 겨울 부트캠프 · 통합 일정**을 선택합니다.
- [PR 양식](.github/pull_request_template.md)에 변경 사항을 체크리스트로 정리하고 테스트한 요청과 응답을 기록합니다. 병합 시 해결할 이슈는 `Closes #번호`로 연결합니다.

## 디렉터리

- [src/](src/) — 백엔드 소스 코드
- [.github/](.github/) — 이슈, 커밋, PR 양식
- [.github/workflows/](.github/workflows/) — 기술 스택 확정 후 추가할 빌드와 테스트 자동화 설정
