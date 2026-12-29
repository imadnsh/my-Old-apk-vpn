.class public abstract LhB1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static final b:Ljava/lang/Object;

.field public static final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LOM0;->b:LOM0;

    new-instance v1, LR71;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, LR71;-><init>(I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, LhB1;->a:Ljava/lang/Object;

    new-instance v1, LR71;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, LR71;-><init>(I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, LhB1;->b:Ljava/lang/Object;

    new-instance v1, LR71;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, LR71;-><init>(I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, LhB1;->c:Ljava/lang/Object;

    return-void
.end method
