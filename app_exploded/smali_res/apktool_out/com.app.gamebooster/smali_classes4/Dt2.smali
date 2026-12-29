.class public final LDt2;
.super LCt2;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LCt2;-><init>()V

    return-void
.end method

.method public constructor <init>(LQt2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LCt2;-><init>(LQt2;)V

    return-void
.end method


# virtual methods
.method public c(ILSw0;)V
    .locals 1

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-static {p1}, LPt2;->a(I)I

    move-result p1

    invoke-virtual {p2}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lwt2;->m(Landroid/view/WindowInsets$Builder;ILandroid/graphics/Insets;)V

    return-void
.end method
