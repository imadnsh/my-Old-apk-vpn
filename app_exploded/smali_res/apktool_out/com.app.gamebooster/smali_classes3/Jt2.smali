.class public LJt2;
.super LIt2;
.source "SourceFile"


# static fields
.field public static final r:LQt2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Lwt2;->g()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v0

    sput-object v0, LJt2;->r:LQt2;

    return-void
.end method

.method public constructor <init>(LQt2;LJt2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, LIt2;-><init>(LQt2;LIt2;)V

    return-void
.end method

.method public constructor <init>(LQt2;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LIt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public g(I)LSw0;
    .locals 1

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, LOt2;->a(I)I

    move-result p1

    invoke-static {v0, p1}, Lwt2;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object p1

    return-object p1
.end method

.method public h(I)LSw0;
    .locals 1

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, LOt2;->a(I)I

    move-result p1

    invoke-static {v0, p1}, Lwt2;->r(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object p1

    return-object p1
.end method

.method public q(I)Z
    .locals 1

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, LOt2;->a(I)I

    move-result p1

    invoke-static {v0, p1}, Lwt2;->p(Landroid/view/WindowInsets;I)Z

    move-result p1

    return p1
.end method
