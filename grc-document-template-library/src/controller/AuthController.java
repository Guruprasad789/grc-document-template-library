@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("USER");

        userRepo.save(user);

        return "User Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody User request) {

        User user = userRepo.findByUsername(request.getUsername())
                .orElseThrow();

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }

    @PostMapping("/refresh")
    public String refresh(@RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        String username = jwtUtil.extractUsername(token);

        return jwtUtil.generateToken(username);
    }
}
