.class public final LtT0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LtT0$a;
    }
.end annotation


# instance fields
.field public final a:LLq0;

.field public final b:LRk2;

.field public final c:LYn0;

.field public final d:LoD;

.field public final e:Ly22;

.field public final f:LQq0;

.field public final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LLq0;LRk2;LYn0;LoD;Ly22;LQq0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "identityModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userSwitcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "operationRepo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModel"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subscriptionModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "identityVerificationService"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lock"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LtT0;->a:LLq0;

    iput-object p2, p0, LtT0;->b:LRk2;

    iput-object p3, p0, LtT0;->c:LYn0;

    iput-object p4, p0, LtT0;->d:LoD;

    iput-object p5, p0, LtT0;->e:Ly22;

    iput-object p6, p0, LtT0;->f:LQq0;

    iput-object p7, p0, LtT0;->g:Ljava/lang/Object;

    return-void
.end method
