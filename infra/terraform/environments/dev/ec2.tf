data "aws_ssm_parameter" "amazon_linux_2023" {
  name = "/aws/service/ami-amazon-linux-latest/al2023-ami-kernel-default-arm64"
}

resource "aws_instance" "nginx" {
  ami = data.aws_ssm_parameter.amazon_linux_2023.value

  instance_type = "t4g.micro"

  subnet_id = aws_subnet.public["ap-northeast-2a"].id

  associate_public_ip_address = true

  vpc_security_group_ids = [aws_security_group.this["nginx"].id]

  iam_instance_profile = aws_iam_instance_profile.ec2_ssm.name

  root_block_device {
    volume_type           = "gp3"
    volume_size           = 8
    encrypted             = true
    delete_on_termination = true
  }

  metadata_options {
    http_endpoint = "enabled"
    http_tokens   = "required"
  }

  depends_on = [
    aws_route.public_internet,
    aws_route_table_association.public,
    aws_iam_role_policy_attachment.ec2_ssm,
    aws_vpc_security_group_egress_rule.https
  ]

  tags = {
    Name = "otboo-dev-nginx"
  }
}
