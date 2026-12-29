.class public abstract LHp2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LGV0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LGV0;

    invoke-direct {v0}, LGV0;-><init>()V

    sget-object v1, LDp2;->d:LDp2;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LCp2;->d:LCp2;

    invoke-virtual {v0, v1, v2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lzp2;->d:Lzp2;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LEp2;->d:LEp2;

    invoke-virtual {v0, v1, v2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LFp2;->d:LFp2;

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, LGV0;->b()LGV0;

    move-result-object v0

    sput-object v0, LHp2;->a:LGV0;

    return-void
.end method
