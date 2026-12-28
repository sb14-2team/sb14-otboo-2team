# 생성 결과

output "current_user_arn" {
  description = "현재 AWS 인증 주체의 ARN"
  value       = data.aws_caller_identity.current.arn
}
