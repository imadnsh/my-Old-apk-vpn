.class public final LdA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LbA;


# static fields
.field public static final a:LdA;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LdA;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LdA;->a:LdA;

    return-void
.end method


# virtual methods
.method public final b(Lh11;FZ)Lh11;
    .locals 4

    float-to-double v0, p2

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "invalid weight; must be greater than zero"

    invoke-static {v0}, Lqw0;->a(Ljava/lang/String;)V

    :goto_0
    new-instance v0, LeK0;

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v2, p2, v1

    if-lez v2, :cond_1

    move p2, v1

    :cond_1
    invoke-direct {v0, p2, p3}, LeK0;-><init>(FZ)V

    invoke-interface {p1, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1
.end method
