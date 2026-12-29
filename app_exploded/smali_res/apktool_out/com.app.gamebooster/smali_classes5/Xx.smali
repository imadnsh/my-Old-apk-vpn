.class public abstract LXx;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LcG1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LcG1;

    sget-object v1, LdG1;->a:[LdG1;

    const/4 v1, 0x0

    const-string v2, "-(STG|DEV)$"

    invoke-direct {v0, v2, v1}, LcG1;-><init>(Ljava/lang/String;I)V

    sput-object v0, LXx;->a:LcG1;

    return-void
.end method
