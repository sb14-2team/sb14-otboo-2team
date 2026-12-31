# OTBOO Infrastructure

Terraform을 활용하여 OTBOO 서비스의 AWS 인프라를 코드로 관리합니다.

## 1. 기술 스택

| 항목              | 구성                   |
|-------------------|------------------------|
| IaC               | Terraform              |
| Cloud Provider    | AWS                    |
| Region            | ap-northeast-2 (Seoul) |
| Terraform Version | >= 1.10, < 2.0         |
| AWS Provider      | ~> 6.0                 |
| Remote State      | Amazon S3              |
| State Lock        | S3 Native Lock         |

## 2. 디렉터리 구조

```text
infra/terraform
├── bootstrap
│   ├── main.tf
│   ├── outputs.tf
│   ├── provider.tf
│   └── versions.tf
└── environments
    └── dev
        ├── backend.tf
        ├── main.tf
        ├── outputs.tf
        ├── providers.tf
        ├── variables.tf
        └── versions.tf
```

### Bootstrap

Terraform State를 관리하기 위한 기반 리소스를 구성합니다.

- S3 State 저장용 버킷
- 버킷 버전 관리
- 퍼블릭 접근 차단
- 서버 측 암호화
- 리소스 삭제 방지 설정

Bootstrap과 서비스 인프라의 생명주기를 분리하여
서비스 인프라 변경 시 State 저장소에 미치는 영향을 최소화합니다.

### Environments

환경별 서비스 인프라를 관리합니다.

현재 dev 환경을 운영하며 향후 필요한 경우 환경을 추가합니다.

## 3. 사전 준비

### 설치 요구사항

- Terraform
- AWS CLI v2
- AWS 리소스 접근 권한

### macOS 설치

```bash
brew tap hashicorp/tap
brew install hashicorp/tap/terraform
brew install awscli
```

### 설치 확인

```bash
terraform version
aws --version
```

### AWS 인증

각자 발급받은 AWS 계정 및 권한을 사용합니다.

```bash
aws login --profile otboo
export AWS_PROFILE=otboo
```

인증 주체를 확인합니다.

```bash
aws sts get-caller-identity
```

## 4. Terraform 실행 방법

프로젝트 루트 디렉터리를 기준으로 실행합니다.

### 초기화

```bash
cd infra/terraform/environments/dev

terraform init
```

Provider를 설치하고 S3 Backend에 연결합니다.

### 코드 포맷 및 유효성 검증

```bash
terraform fmt -check
terraform validate
```

### 변경사항 확인

```bash
terraform plan
```

실제 리소스 변경 전 생성, 수정, 삭제 대상과
예상 비용을 검토합니다.

### 변경사항 적용

인프라 담당자가 변경 계획을 검토한 후 실행합니다.

```bash
terraform plan -out=dev.tfplan
terraform apply dev.tfplan
```

### 적용 결과 확인

```bash
terraform state list
terraform output
terraform plan
```

추가 변경사항이 없는지 확인합니다.

## 5. State 관리

### Remote State

개발 환경의 Terraform State는 S3 Backend에서 관리합니다.

| 항목       | 설정                  |
|------------|-----------------------|
| Backend    | S3                    |
| State Key  | dev/terraform.tfstate |
| Versioning | Enabled               |
| Encryption | SSE-S3                |
| State Lock | Enabled               |

### State Lock

여러 작업자가 동시에 Terraform을 실행할 때 발생할 수 있는
State 변경 충돌을 방지하기 위해 S3 Native Lock을 사용합니다.

잠금 충돌 발생 시 다른 Terraform 작업의 실행 여부를
먼저 확인합니다.

```bash
terraform plan -lock-timeout=60s
```

### Bootstrap State

Bootstrap State는 현재 인프라 담당자의 로컬 환경에서
별도로 관리합니다.

Bootstrap 리소스는 최초 구성 시 생성하며,
기존 State 없이 다시 apply하지 않습니다.

## 6. Git 관리 정책

| 파일                | Git 관리 여부 |
|---------------------|---------------|
| *.tf                | 포함          |
| .terraform.lock.hcl | 포함          |
| .terraform/         | 제외          |
| *.tfstate           | 제외          |
| *.tfstate.*         | 제외          |
| *.tfvars            | 제외          |
| *.tfvars.json       | 제외          |
| *.tfplan            | 제외          |

## 7. 인프라 변경 절차

1. 인프라 변경 이슈 생성
2. 작업 브랜치 생성
3. Terraform 코드 작성
4. 코드 포맷 및 유효성 검증
5. Terraform Plan 및 예상 비용 검토
6. Pull Request 생성 및 리뷰
7. 인프라 변경 적용
8. 리소스 상태 및 서비스 정상 동작 확인

## 8. 주의사항

- AWS Access Key 및 Secret Key를 코드에 포함하지 않습니다.
- Terraform State 파일을 Git에 커밋하지 않습니다.
- Terraform 관리 리소스의 콘솔 직접 변경을 지양합니다.
- Bootstrap State는 별도로 안전하게 백업합니다.
- terraform destroy 실행 전 삭제 대상과 영향 범위를 확인합니다.
- State Lock을 임의로 강제 해제하지 않습니다.
- 로컬 애플리케이션 개발에는 Terraform 실행이 필요하지 않습니다.

## 9. 네트워크 아키텍처

### 네트워크 구성

| 리소스             | CIDR         | 용도               |
|--------------------|--------------|--------------------|
| VPC                | 10.0.0.0/16  | 개발 환경 네트워크 |
| Public Subnet      | 10.0.1.0/24  | Nginx, NAT Gateway |
| Private App Subnet | 10.0.11.0/24 | API, Batch         |
| Private DB Subnet  | 10.0.21.0/24 | PostgreSQL, Redis  |

현재 단일 가용 영역(ap-northeast-2a)으로 구성하며,
향후 다중 가용 영역 확장을 고려하여 서브넷을 관리합니다.

### 네트워크 구조

```mermaid
flowchart TD
    Internet[Internet]
    subgraph VPC["VPC 10.0.0.0/16"]
        IGW[Internet Gateway]

        subgraph Public["Public Subnet"]
            Nginx[Nginx]
            NAT[NAT Gateway - Optional]
        end

        subgraph App["Private App Subnet"]
            API[Spring Boot]
            Batch[Batch]
        end

        subgraph DB["Private DB Subnet"]
            PostgreSQL[(PostgreSQL)]
            Redis[(Redis)]
        end
    end

    Internet <--> IGW
    IGW --> Nginx
    Nginx --> API
    API --> PostgreSQL
    API --> Redis
    Batch --> PostgreSQL
    API --> NAT
    Batch --> NAT
    NAT --> IGW
```

서버 및 데이터베이스는 향후 배치 예정입니다.

### 라우팅 정책

| Subnet      | Destination | Target                |
|-------------|-------------|-----------------------|
| Public      | 0.0.0.0/0   | Internet Gateway      |
| Private App | 0.0.0.0/0   | NAT Gateway 활성화 시 |
| Private DB  | VPC CIDR    | Local                 |

모든 서브넷은 VPC 내부 통신을 위한 Local 경로를 가집니다.

### Security Group

| Source             | Destination | Protocol | Port |
|--------------------|-------------|----------|------|
| Internet           | Nginx       | TCP      | 80   |
| Nginx              | Application | TCP      | 8080 |
| Application        | PostgreSQL  | TCP      | 5432 |
| Application        | Redis       | TCP      | 6379 |
| Nginx, Application | External    | TCP      | 443  |

내부 서비스 간 통신은 Security Group 참조 방식으로 관리합니다.
DB 계층에는 인터넷 기본 경로를 구성하지 않습니다.

### NAT Gateway

개발 환경의 비용 절감을 위해 기본적으로 비활성화합니다.

```bash
terraform plan -var="enable_nat_gateway=true"
```

활성화 시 다음 리소스가 추가됩니다.

- Elastic IP
- NAT Gateway
- Private App Subnet 인터넷 기본 경로

NAT Gateway는 사용 시간과 데이터 처리량에 따라 비용이 발생합니다.
비활성화 시 Private App Subnet의 인터넷 통신이 제한됩니다.