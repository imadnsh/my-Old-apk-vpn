.class public final LMP;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LMP;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LMP;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LMP;->a:LMP;

    return-void
.end method


# virtual methods
.method public final a(Landroid/animation/AnimatorSet;)V
    .locals 1

    const-string v0, "animatorSet"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->reverse()V

    return-void
.end method

.method public final b(Landroid/animation/AnimatorSet;J)V
    .locals 1

    const-string v0, "animatorSet"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Landroid/animation/AnimatorSet;->setCurrentPlayTime(J)V

    return-void
.end method
