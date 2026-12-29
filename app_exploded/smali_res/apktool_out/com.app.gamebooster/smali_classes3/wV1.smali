.class public final LwV1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxV1;


# static fields
.field public static final a:LwV1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LwV1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LwV1;->a:LwV1;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "SizeMode.Single"

    return-object v0
.end method
