.class public final LOg0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:[LqF0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LGt1;

    const-string v1, "appManagerDataStore"

    const-string v2, "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    const-class v3, LOg0;

    invoke-direct {v0, v1, v2, v3}, LGt1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->i(LGt1;)LmF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    sput-object v1, LOg0;->a:[LqF0;

    return-void
.end method

.method public static final a(LOg0;Ljava/lang/String;)LZq1;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v0, "provider:"

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object p0

    return-object p0
.end method
