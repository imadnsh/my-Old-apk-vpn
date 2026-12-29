.class public final enum LVT;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final enum a:LVT;

.field public static final synthetic b:[LVT;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LVT;

    const-string v1, "INSTANCE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LVT;->a:LVT;

    filled-new-array {v0}, [LVT;

    move-result-object v0

    sput-object v0, LVT;->b:[LVT;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LVT;
    .locals 1

    const-class v0, LVT;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LVT;

    return-object p0
.end method

.method public static values()[LVT;
    .locals 1

    sget-object v0, LVT;->b:[LVT;

    invoke-virtual {v0}, [LVT;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LVT;

    return-object v0
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 0

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "DirectExecutor"

    return-object v0
.end method
