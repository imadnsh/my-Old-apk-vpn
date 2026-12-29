.class public final LLP;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LLP;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LLP;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LLP;->a:LLP;

    return-void
.end method


# virtual methods
.method public final a(Landroid/animation/AnimatorSet;)J
    .locals 2

    const-string v0, "animatorSet"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->getTotalDuration()J

    move-result-wide v0

    return-wide v0
.end method
