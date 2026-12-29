.class public final LWJ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lum;
.implements LEE;


# instance fields
.field public final a:LIU0;

.field public final b:Lxm;

.field public c:LHS1;


# direct methods
.method public constructor <init>(LIU0;Lym;LVJ1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWJ1;->a:LIU0;

    iget-object p1, p3, LVJ1;->a:LVb;

    invoke-interface {p1}, LVb;->l0()Lxm;

    move-result-object p1

    iput-object p1, p0, LWJ1;->b:Lxm;

    invoke-virtual {p2, p1}, Lym;->f(Lxm;)V

    invoke-virtual {p1, p0}, Lxm;->a(Lum;)V

    return-void
.end method

.method public static c(II)I
    .locals 2

    div-int v0, p0, p1

    xor-int v1, p0, p1

    if-gez v1, :cond_0

    mul-int v1, v0, p1

    if-eq v1, p0, :cond_0

    add-int/lit8 v0, v0, -0x1

    :cond_0
    mul-int/2addr v0, p1

    sub-int/2addr p0, v0

    return p0
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, LWJ1;->a:LIU0;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    return-void
.end method
