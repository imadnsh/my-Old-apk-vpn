.class public final LBP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LhM1;


# static fields
.field public static final f:Ljava/util/logging/Logger;


# instance fields
.field public final a:LbB0;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Ld01;

.field public final d:LH20;

.field public final e:Lu42;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, Lxe2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, LBP;->f:Ljava/util/logging/Logger;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Ld01;LbB0;LH20;Lu42;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBP;->b:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LBP;->c:Ld01;

    iput-object p3, p0, LBP;->a:LbB0;

    iput-object p4, p0, LBP;->d:LH20;

    iput-object p5, p0, LBP;->e:Lu42;

    return-void
.end method
