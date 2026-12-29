.class public abstract LSc1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA31;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LA31;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LA31;-><init>(I)V

    sput-object v0, LSc1;->a:LA31;

    return-void
.end method

.method public static final a()LA31;
    .locals 1

    new-instance v0, LA31;

    invoke-direct {v0}, LA31;-><init>()V

    return-object v0
.end method
