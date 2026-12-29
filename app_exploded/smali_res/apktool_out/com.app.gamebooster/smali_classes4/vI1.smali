.class public abstract LvI1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, LvI1;->a:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static a()Ljava/util/LinkedHashMap;
    .locals 1

    sget-object v0, LvI1;->a:Ljava/util/LinkedHashMap;

    return-object v0
.end method
