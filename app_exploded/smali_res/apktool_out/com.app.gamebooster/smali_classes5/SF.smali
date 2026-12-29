.class public abstract LSF;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LT41;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LT41;

    new-instance v1, LFc1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/16 v2, 0x12

    invoke-direct {v0, v1, v2}, LT41;-><init>(Ljava/lang/Object;I)V

    sput-object v0, LSF;->a:LT41;

    return-void
.end method
