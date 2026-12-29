.class public interface abstract LLj0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LNK0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LLK0;

    sget-object v0, LLK0;->a:Ljava/util/Map;

    new-instance v1, LNK0;

    invoke-direct {v1, v0}, LNK0;-><init>(Ljava/util/Map;)V

    sput-object v1, LLj0;->a:LNK0;

    return-void
.end method


# virtual methods
.method public abstract a()Ljava/util/Map;
.end method
