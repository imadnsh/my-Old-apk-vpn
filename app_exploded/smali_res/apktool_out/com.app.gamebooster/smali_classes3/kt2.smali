.class public abstract Lkt2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljt2;


# static fields
.field public static final a:LOl1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcq1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcq1;-><init>(I)V

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    sput-object v0, Lkt2;->a:LOl1;

    return-void
.end method
