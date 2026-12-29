.class public abstract LfQ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:I

.field public static final b:LpV;

.field public static final c:LpV;

.field public static final d:LpV;

.field public static final e:LpV;

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0x64

    const/16 v1, 0xc

    const-string v2, "kotlinx.coroutines.semaphore.maxSpinCycles"

    invoke-static {v0, v1, v2}, LC90;->f0(IILjava/lang/String;)I

    move-result v0

    sput v0, LfQ1;->a:I

    new-instance v0, LpV;

    const-string v2, "PERMIT"

    const/4 v3, 0x2

    invoke-direct {v0, v2, v3}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LfQ1;->b:LpV;

    new-instance v0, LpV;

    const-string v2, "TAKEN"

    invoke-direct {v0, v2, v3}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LfQ1;->c:LpV;

    new-instance v0, LpV;

    const-string v2, "BROKEN"

    invoke-direct {v0, v2, v3}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LfQ1;->d:LpV;

    new-instance v0, LpV;

    const-string v2, "CANCELLED"

    invoke-direct {v0, v2, v3}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LfQ1;->e:LpV;

    const-string v0, "kotlinx.coroutines.semaphore.segmentSize"

    const/16 v2, 0x10

    invoke-static {v2, v1, v0}, LC90;->f0(IILjava/lang/String;)I

    move-result v0

    sput v0, LfQ1;->f:I

    return-void
.end method
