import Foundation
import Testing
@testable import JARVIS

@Suite(.serialized) struct NodeServiceManagerTests {
    @Test func `builds node service commands with current CLI shape`() throws {
        let tmp = try makeTempDirForTests()
        CommandResolver.setProjectRoot(tmp.path)

        let jarvisPath = tmp.appendingPathComponent("node_modules/.bin/jarvis")
        try makeExecutableForTests(at: jarvisPath)

        let start = NodeServiceManager._testServiceCommand(["start"])
        #expect(start == [jarvisPath.path, "node", "start", "--json"])

        let stop = NodeServiceManager._testServiceCommand(["stop"])
        #expect(stop == [jarvisPath.path, "node", "stop", "--json"])
    }
}
