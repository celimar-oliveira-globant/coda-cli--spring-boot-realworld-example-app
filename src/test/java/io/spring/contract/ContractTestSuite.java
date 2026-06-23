package io.spring.contract;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Contract Test Suite - Safety Net Validation")
@SelectClasses({
  // REST Contract Tests
  io.spring.contract.rest.ArticlesContractTest.class,
  io.spring.contract.rest.UsersContractTest.class,
  io.spring.contract.rest.CommentsContractTest.class,
  io.spring.contract.rest.TagsContractTest.class,
  io.spring.contract.rest.AuthenticationContractTest.class,
  io.spring.contract.rest.ProfileContractTest.class,
  io.spring.contract.rest.FollowingContractTest.class,
  io.spring.contract.rest.CurrentUserContractTest.class,

  // GraphQL Contract Tests
  io.spring.contract.graphql.GraphQLContractTest.class,
  io.spring.contract.graphql.GraphQLMutationContractTest.class
})
public class ContractTestSuite {
  // This suite runs all contract tests together for comprehensive validation
  // Used by CI pipeline to ensure < 2 minutes execution target
}
